(ns ring-reitit-poc.core
  (:require [org.httpkit.server :as http-kit]
            [ring-reitit-poc.routing :refer [app]]))

(defn -main [& _]
  (println "Starting on http://localhost:3000")
  (http-kit/run-server app {:port 3000}))
