(ns mindful.handler
  (:require [mindful.routes :refer [routes]]
            [reitit.ring :as ring]
            [reitit.ring.middleware.parameters :as parameters]
            [ring.middleware.reload :as reload]
            [ring.middleware.refresh :as refresh]
            [ring.middleware.json :refer [wrap-json-body]]
            [ring.middleware.keyword-params :refer [wrap-keyword-params]]))

(defn dev-router
  "Dynamic routing for development"
  [opts]
  #(ring/router (routes) opts))

(defn prod-router
  "Static routing for production with better performance"
  [opts]
  (constantly (ring/router (routes) opts)))

(defn middlewares [env]
  (let [default-middlewares [parameters/parameters-middleware
                             wrap-keyword-params
                             #(wrap-json-body % {:keywords? true})
                             #_#(wrap-resource % "public")]
        dev-middlewares (concat default-middlewares
                                [reload/wrap-reload
                                 refresh/wrap-refresh])]

    (if (= env :dev)
      dev-middlewares
      default-middlewares)))

(defn app [env repos]
  (let [router-options {:data {:repos repos}}]
    (ring/ring-handler
     (if (= env :dev)
       ((dev-router router-options))
       ((prod-router router-options)))

     (ring/routes
      (ring/redirect-trailing-slash-handler)
      #_(ring/create-resource-handler {:path "/"})
      (ring/create-default-handler
       {:not-found          (constantly {:status 404 :body "Not found"})
        :method-not-allowed (constantly {:status 405 :body "Method not allowed"})
        :not-acceptable     (constantly {:status 406 :body "Not acceptable"})}))

     {:middleware (middlewares env)})))
