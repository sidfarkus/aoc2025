(ns advent-of-code.day-02
  (:require [advent-of-code.util :refer [supersplit tap]]))

(defn half-filter [num] (apply = (split-at (quot (count (str num)) 2) (str num))))
(defn multi-filter [num]
  (let [nums (str num)]
    (some true? (map (fn [x] (let [parts (partition x x "XXXXX" nums)] (and (> (count parts) 1) (apply = parts)))) (range 1 6)))
    ))
(defn solve [input f] (->> (supersplit [#"," #"-"] input)
                           (mapcat (fn [[start end]] (range (read-string start) (inc (read-string end)))))
                           (filter f)
                           (reduce +)))

(defn part-1
  "Day 02 Part 1"
  [input]
  (solve input half-filter))

(defn part-2
  "Day 02 Part 2"
  [input]
  (solve input multi-filter))
