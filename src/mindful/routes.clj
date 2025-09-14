(ns mindful.routes
  (:require
   [mindful.pages.home :refer [home-page]]))

(defn routes []
  [["/" {:get #'home-page}]
   ["/css/bundle.css" {:get (fn [_req]
                              {:status  200
                               :headers {"Content-Type" "text/css"}
                               :body    (slurp "resources/public/css/bundle.css")})}]])

