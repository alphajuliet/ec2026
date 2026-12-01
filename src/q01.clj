(ns q01
  (:require [clojure.string :as str]
            [util :as util]))

(defn read-data
  [f]
  (-> f
      slurp
      str/trim-newline
      (str/split #",")   
      (as-> <> (map Integer/parseInt <>))))

(defn upper-gap
  "Find the distance between n and the next higher number from the sequence"
  [coll n]
  (->> coll
       (drop-while #(> n %))
       first
       (util/swap - n)))

(defn part1
  "Solution for part 1"
  [fname]
  (let [squares (map #(* % %) (range 50))]
    (->> fname
         read-data
         (map (partial upper-gap squares))
         (apply +))))
  
(defn part2
  "Solution for part 2"
  [fname]
  (let [walls (map #(- (* 4 %) 4) (range 3 10000))]
    (->> fname
         read-data
         (map (partial upper-gap walls))
         (apply +))))
  
(defn part3
  "Solution for part 3"
  [fname]
  (let [walls (map #(dec (* % %)) (range 3 10000 2))]
    (->> fname
         read-data
         (map (partial upper-gap walls))
         (apply +))))


(def testf1 "data/q01_p1_test.txt")
(def inputf1 "data/q01_p1.txt")
(def testf2 "data/q01_p1_test.txt")
(def inputf2 "data/q01_p2.txt")
(def testf3 "data/q01_p1_test.txt")
(def inputf3 "data/q01_p3.txt")

(comment
  (part1 testf1)
  (part1 inputf1)

  (part2 testf2)
  (part2 inputf2)

  (part3 testf3)
  (part3 inputf3))
;; The End
