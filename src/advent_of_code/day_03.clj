(ns advent-of-code.day-03
  (:require [clojure.string :as str]))
(defn biggest-joltage
  [digits line]
  (->> (map-indexed (fn [i itm] [(Character/digit itm 10) i]) line)
       (sort (comp - compare))
       )
)

(defn part-1
  "Day 03 Part 1"
  [input]
  (->> (str/split-lines input)
       (map (partial biggest-joltage 2))
       ;(reduce +)
       ))

(defn part-2
  "Day 03 Part 2"
  [input]
  input)
