(ns bird-watcher)

(def last-week [0 2 5 3 7 8 4])

(defn today [birds]
  (peek birds))


(defn inc-bird [birds]
  (assoc birds (dec (count birds)) (inc (peek birds))))


(defn day-without-birds? [birds]
 (boolean (some zero? birds)))


(defn n-days-count [birds n]
  (reduce + (take n birds)))


(defn is-more-than-five? [number]
  (>= number 5))

(defn busy-days [birds]
  (count (filter is-more-than-five? birds)))

(defn odd-week? [birds]
  (cond 
   	(= birds [0 1 0 1 0 1 0]) true
    (= birds [1 0 1 0 1 0 1]) true
  	:else false))

(odd-week? last-week)