(ns mindful.utils.layout
  (:require
   [dev.onionpancakes.chassis.core :as h]))

(defn page-layout
  [body]
  [h/doctype-html5 ; Raw string for <!DOCTYPE html>
   [:html
    [:head
     [:meta {:charset "utf-8"}]
     [:title "My Blog"]
     [:script {:type "module"
               :src  "https://cdn.jsdelivr.net/gh/starfederation/datastar@main/bundles/datastar.js"}]
     [:link {:rel  "stylesheet"
             :type "text/css"
             :href "/css/bundle.css"}]
     [:link {:rel "preconnect", :href "https://fonts.googleapis.com"}]
     [:link
      {:rel "preconnect",
       :href "https://fonts.gstatic.com",
       :crossorigin ""}]
     [:link
      {:href
       "https://fonts.googleapis.com/css2?family=Inter:ital,opsz,wght@0,14..32,100..900;1,14..32,100..900&display=swap",
       :rel "stylesheet"}]]
    [:body body]]])
