(ns ring-reitit-poc.handlers.items)

(defonce items (atom {1 {:id 1 :name "Widget" :price 9.99}
                      2 {:id 2 :name "Gadget" :price 19.99}}))

(defn list-items [_]
  {:status 200 :body (vals @items)})

(defn get-item [req]
  (let [id   (-> req :path-params :id parse-long)
        item (get @items id)]
    (if item
      {:status 200 :body item}
      {:status 404 :body {:error "not found"}})))

(defn create-item [req]
  (let [body (:body req)
        id   (->> @items keys (cons 0) (apply max) inc)
        item (assoc body :id id)]
    (swap! items assoc id item)
    {:status 201 :body item}))
