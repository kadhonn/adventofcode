{-# OPTIONS_GHC -Wno-incomplete-patterns #-}
{-# HLINT ignore "Eta reduce" #-}
{-# OPTIONS_GHC -Wno-incomplete-uni-patterns #-}
{-# OPTIONS_GHC -Wno-missing-signatures #-}
{-# OPTIONS_GHC -Wno-unrecognised-pragmas #-}

module Day16_2
  ( run,
  )
where

import Control.Concurrent
import Data.Char
import Data.HashSet qualified as S
import Data.Heap qualified as H
import Data.List
import Data.HashMap.Strict qualified as M
import Data.Maybe
import Data.Vector qualified as V
import Debug.Trace
import System.IO
import Text.Regex
import Utils

run :: String -> IO ()
run input = do
  let inputField = fromList $ lines input
      start = head $ findPositions (== 'S') inputField
      end = head $ findPositions (== 'E') inputField
      field = setPoint '.' (setPoint '.' inputField end) start
      newState = Right (State H.empty M.empty)
      result = newState >>= addMove field (0, (start, EAST)) >>= solve end field
  printField field
  print start
  print end
  print result

addMove :: Field Char -> (Int, DPoint) -> State -> Either Int State
addMove field (cost, dPoint) s@(State heap alreadySeen)
  --  | isInvalidMove field dPoint = traceShow ("invalidMove" ++ (show dPoint)) $ Right s
  --  | S.member dPoint alreadySeen = traceShow ("alreadySeen" ++ (show dPoint)) $ Right s
  | isInvalidMove field dPoint = Right s
  | M.member dPoint alreadySeen = Right s
  | otherwise = Right (State (H.insert (H.Entry cost dPoint) heap) alreadySeen)

isInvalidMove :: Field Char -> DPoint -> Bool
isInvalidMove field (point, _) = not (isInBounds field point && getPoint field point == '.')

solve :: Point -> Field Char -> State -> Either Int State
solve end field state@(State heap alreadySeen) =
  let (H.Entry cost nextMove, newHeap) = fromJust (H.viewMin heap)
      isAlreadySeen = M.member nextMove alreadySeen
      isEnd = end == fst nextMove
      addMove' = addMove field
      solve' = solve end field
      (alreadySeenCost, seenSet) = M.findWithDefault (cost, S.empty) nextMove alreadySeen
      newAlreadySeen = if alreadySeenCost < cost then alreadySeen else M.insert nextMove (S.union seenSet oldMoves) alreadySeen
   in if isEnd
        then
          Left cost
        else
          if isAlreadySeen
            then
              Right (State newHeap alreadySeen)
                >>= solve'
            else
              Right (State newHeap newAlreadySeen)
                >>= addMove' (cost + 1000, turnLeft nextMove)
                >>= addMove' (cost + 1000, turnRight nextMove)
                >>= addMove' (cost + 1, moveForward nextMove)
                >>= solve'

data State = State
  { heap :: H.Heap (H.Entry Int DPoint),
    alreadySeen :: M.HashMap DPoint (Int, S.HashSet Point)
  }
  deriving (Eq, Show)