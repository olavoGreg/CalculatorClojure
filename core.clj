(ns calculadora.core
  (:gen-class))

  (def opcoesPossiveis #{"0" "1" "2" "3" "4"})  
  
  (defn reiniciaValor [_ valor]
    valor)

  (defn opcao->operacao [opcao]
    (case 
    opcao 
     "0" + "1" - "2" / "3" * "4" reiniciaValor))



  (defn exibeValor [valor]

    (println "====================")
    (println valor)
    (println "====================") 
  )

  (defn exibeOpcoes []
    (println "MENU DE OPÇÕES")
    (println "0 - ADIÇÃO")
    (println "1 - SUBTRAÇÃO")
    (println "2 - DIVISÃO")
    (println "3 - MULTIPLICAÇÃO")
    (println "4 - INICIAR COM NOVO VALOR")
    (println "5 - DESLIGAR CALCULADORA")
  )

(defn calculadora []

  (println "Iniciando a Calculadora")
  (println "Insira o Valor Inicial: ")

  (loop [valorAtual (parse-double(read-line))]
    (exibeValor valorAtual)
    (exibeOpcoes)
    (let [opcao (read-line)]
      (cond (= opcao "5") (println "Desligando A Calculadora")
        (not (contains? opcoesPossiveis opcao))
        (do (println "Opção Inválida")
          (recur valorAtual))
          
         :else (do (println "Insira um valor para a operação: ")
               (let [valor (parse-double (read-line))]
               (recur ((opcao->operacao opcao) valorAtual valor)))))
      )))

(defn -main [& args]
  (calculadora))
