(ns mindful.main
  (:require [org.httpkit.server :refer [run-server]]
            [integrant.core :as ig]
            [mindful.handler :as handler]))

;; ========= INITIALIZATION =========
;; Initialize the Jetty adapter
(defmethod ig/init-key :adapter/server
  [_ {:keys [handler], :as opts}]
  (run-server handler
              (-> opts
                  (dissoc handler)
                  (assoc :join? false)))
  (prn "Server started on port" (:port opts)))

(defmethod ig/init-key :app/handler
  [_ {:keys [env repos]}]
  (handler/app env repos))

(defmethod ig/init-key :config/env
  [_ env]
  (case env
    :dev  (do (println "Development environment")
              :dev)
    :prod (do (println "Production environment")
              :prod)))

;; =============== CLOSING ==============
;; Close Jetty server
(defmethod ig/halt-key! :adapter/server
  [_ server]
  (server))

(def config
  {:adapter/server {:handler (ig/ref :app/handler), :port 4000},
   :app/handler    {:env   (ig/ref :config/env),
                    :repos []}
   :config/env      :dev})

;; =============== MAIN ================
(defn -main [] (ig/init config))

