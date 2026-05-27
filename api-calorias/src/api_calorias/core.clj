(ns api-calorias.core
  (:gen-class))

(defn -main
  "Nosso prório main"
  [& args]
  (println "Temos" (count args) "argumento(s)")
  (println "Os argumentos são:" args))



