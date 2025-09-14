(ns mindful.utils.cx
  (:require
   [clojure.string :as string]))

(defn cx [& classes]
  (->> classes
       (remove nil?)
       (string/join " ")))
