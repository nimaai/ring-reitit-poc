(ns ring-reitit-poc.routes
  (:require [reitit.ring :as reitit-ring]
            [reitit.swagger :as swagger]
            [reitit.swagger-ui :as swagger-ui]
            [ring-reitit-poc.handlers.items :as h]))

(def routes
  [["/api/swagger.json"
    {:get {:no-doc  true
           :handler (swagger/create-swagger-handler)}}]
   ["/api/items"
    {:swagger {:tags ["items"]}
     :get  {:summary "List items"  :handler h/list-items}
     :post {:summary "Create item" :handler h/create-item}}]
   ["/api/items/:id"
    {:swagger {:tags ["items"]}
     :get {:summary "Get item by id" :handler h/get-item}}]])

(def handler
  (reitit-ring/routes
    (swagger-ui/create-swagger-ui-handler
      {:path "/swagger-ui" :url "/api/swagger.json"})
    (reitit-ring/ring-handler
      (reitit-ring/router
        routes
        {:data {:swagger {:info {:title "Items API" :version "0.1.0"}}}}))))
