(ns mindful.utils.response
  (:require
   [charred.api :as charred]
   [dev.onionpancakes.chassis.compiler :as hc]
   [dev.onionpancakes.chassis.core :as h]
   [mindful.utils.layout :refer [page-layout]]
   [ring.util.response :as resp]
   [starfederation.datastar.clojure.api :as d*]))

(def ^:private bufSize 1024)
(def read-json (charred/parse-json-fn {:async? false :bufsize bufSize}))

(defn get-signals [req]
  (-> req d*/get-signals read-json))

(defn ->frag
  "Convert a template to a fragment.
   A fragment is a piece of HTML that can be inserted into a page."
  [template]
  (h/html (hc/compile template)))

(defn ->page
  "Construct a page from a template.
   A page is, unlike a fragment, a full HTML document."
  [body]
  (->frag (page-layout body)))

(defn ->page-response [body]
  (-> body
      (->page)
      (resp/response)
      (resp/content-type "text/html")))

