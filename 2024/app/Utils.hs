module Utils
  ( Field,
    Point,
    neighbours,
    setPoint,
    neighboursBounded,
    isInBounds,
    fromList,
    printField,
    getPoint,
    addPoints,
    height,
    width,
    findPositions,
    isHorizontal,
    toPoint,
    fromPoint,
    moveDirection,
    moveForward,
    turnLeft,
    turnRight,
    Direction (NORD, EAST, SOUTH, WEST),
    DPoint,
  )
where

import Data.Char
import Data.Hashable
import Data.List
import Data.Map qualified as M
import Data.Set qualified as Set
import Data.Vector qualified as V

type Field a = V.Vector (V.Vector a)

type Point = (Int, Int)

neighbours :: Point -> [Point]
neighbours (x, y) = [(x + 1, y), (x - 1, y), (x, y + 1), (x, y - 1)]

neighboursBounded :: Field a -> Point -> [Point]
neighboursBounded field (x, y) = filter (isInBounds field) [(x + 1, y), (x - 1, y), (x, y + 1), (x, y - 1)]

getPoint :: Field a -> Point -> a
getPoint f (x, y) = f V.! y V.! x

setPoint :: a -> Field a -> Point -> Field a
setPoint a field (x, y) = field V.// [(y, (field V.! y) V.// [(x, a)])]

addPoints :: Point -> Point -> Point
addPoints (x1, y1) (x2, y2) = (x1 + x2, y1 + y2)

isInBounds :: Field a -> Point -> Bool
isInBounds field (x, y) = x >= 0 && y >= 0 && y < length field && x < length (field V.! y)

fromList :: [[a]] -> Field a
fromList = V.fromList . map V.fromList

class FieldPrintable a where
  printForField :: a -> Char

instance FieldPrintable Char where
  printForField = id

instance FieldPrintable Int where
  printForField = head . show

printField :: (FieldPrintable a) => Field a -> IO ()
printField vector = do
  let field = V.toList (V.map V.toList vector)
      printLine = mconcat . map (putChar . printForField)
      printLines = map printLine field
      printLinesLn = map (`mappend` putStrLn "") printLines
  mconcat printLinesLn

width :: Field a -> Int
width = length . V.head

height :: Field a -> Int
height = length

findPositions :: (a -> Bool) -> Field a -> [Point]
findPositions filter field = [(x, y) | x <- [0 .. (width field) - 1], y <- [0 .. (height field) - 1], filter (getPoint field (x, y))]

isHorizontal :: Point -> Bool
isHorizontal (_, y) = y == 0

data Direction = NORD | EAST | SOUTH | WEST deriving (Ord, Eq, Show, Enum)

instance Hashable Direction where hashWithSalt = hashUsing fromEnum

toPoint :: Direction -> Point
toPoint NORD = (0, -1)
toPoint EAST = (1, 0)
toPoint SOUTH = (0, 1)
toPoint WEST = (-1, 0)

fromPoint :: Point -> Direction
fromPoint (0, -1) = NORD
fromPoint (1, 0) = EAST
fromPoint (0, 1) = SOUTH
fromPoint (-1, 0) = WEST
fromPoint o = error $ "unkown direction: " ++ show o

moveDirection :: Direction -> Point -> Point
moveDirection d (px, py) =
  let (dx, dy) = toPoint d
   in (px + dx, py + dy)

type DPoint = (Point, Direction)

turnLeft :: DPoint -> DPoint
turnLeft (p, NORD) = (p, WEST)
turnLeft (p, d) = (p, pred d)

turnRight :: DPoint -> DPoint
turnRight (p, WEST) = (p, NORD)
turnRight (p, d) = (p, succ d)

moveForward :: DPoint -> DPoint
moveForward (p, d) = (moveDirection d p, d)