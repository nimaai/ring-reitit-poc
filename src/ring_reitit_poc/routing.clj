(ns ring-reitit-poc.routing
  (:require [ring-reitit-poc.routes :as routes]
            [ring.middleware.json :refer [wrap-json-body wrap-json-response]]
            [ring.middleware.content-type :refer [wrap-content-type]]))

(defn wrap-not-found [handler]
  (fn [req]
    (or (handler req) {:status 404 :body {:error "not found"}})))

(defn wrap-catch [handler]
  (fn [req]
    (try (handler req)
         (catch clojure.lang.ExceptionInfo e
           {:status (or (-> e ex-data :status) 500) :body (ex-message e)})
         (catch Exception _
           {:status 500 :body "Internal Server Error"}))))

(def app
  (-> routes/handler
      wrap-not-found
      (wrap-json-body {:keywords? true})
      wrap-json-response
      wrap-catch
      wrap-content-type))
