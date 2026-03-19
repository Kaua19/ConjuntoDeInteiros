	# 🔢 IntegerSet — Conjunto de Inteiros em Java

	> Exercício de estrutura de dados implementando operações de teoria dos conjuntos com arrays booleanos em Java.

	---

	## 📌 Sobre o Projeto

	Este projeto implementa a classe **`IntegerSet`**, que representa um conjunto matemático de inteiros no intervalo de **0 a 100**.

	Internamente, o conjunto é armazenado como um **array de booleanos** de 101 posições, onde:
	- `a[i] = true` → o inteiro `i` **está** no conjunto
	- `a[i] = false` → o inteiro `i` **não está** no conjunto

	---

	## 🧩 Funcionalidades

	| Método | Descrição |
	|---|---|
	| `IntegerSet()` | Construtor — inicializa o conjunto vazio |
	| `static union(a, b)` | Retorna a **união** de dois conjuntos |
	| `static intersection(a, b)` | Retorna a **interseção** de dois conjuntos |
	| `insertElement(k)` | Insere o inteiro `k` no conjunto |
	| `deleteElement(m)` | Remove o inteiro `m` do conjunto |
	| `isEqualTo(other)` | Verifica se dois conjuntos são **iguais** |
	| `toString()` | Exibe os elementos do conjunto (ou `---` se vazio) |

	---

	## 🧮 Conceitos de Teoria dos Conjuntos

	```
	União (A ∪ B):        {1, 2, 3} ∪ {2, 3, 4} = {1, 2, 3, 4}
	Interseção (A ∩ B):   {1, 2, 3} ∩ {2, 3, 4} = {2, 3}
	Conjunto Vazio:        ---
	```

	---

	## 📁 Estrutura do Projeto

	```
	IntegerSet/
	├── src/
	│   └── IntegerSet.java       # Classe principal com todos os métodos
	│   └── Main.java             # Programa de teste
	└── README.md
	```

	---

	## ▶️ Como Executar

	### Pré-requisitos
	- Java JDK 8 ou superior

	### Compilar e rodar

	```bash
	# Compilar
	javac src/IntegerSet.java src/Main.java

	# Executar
	java -cp src Main
	```

	---

	## 💡 Exemplo de Uso

	```java
	IntegerSet a = new IntegerSet();
	IntegerSet b = new IntegerSet();

	a.insertElement(10);
	a.insertElement(20);
	a.insertElement(30);

	b.insertElement(20);
	b.insertElement(30);
	b.insertElement(40);

	System.out.println("Conjunto A: " + a);             // 10 20 30
	System.out.println("Conjunto B: " + b);             // 20 30 40

	IntegerSet u = IntegerSet.union(a, b);
	System.out.println("União: " + u);                  // 10 20 30 40

	IntegerSet i = IntegerSet.intersection(a, b);
	System.out.println("Interseção: " + i);             // 20 30

	System.out.println("São iguais? " + a.isEqualTo(b)); // false

	a.deleteElement(10);
	System.out.println("A após deletar 10: " + a);      // 20 30

	System.out.println("A == B? " + a.isEqualTo(b));    // false
	```

	---

	## 📚 Referência

	Exercício baseado no livro:

	> **Java: Como Programar** — Paul Deitel & Harvey Deitel  
	> Capítulo sobre Classes e Objetos — Exercício: *Conjunto de Inteiros*

	---

	## 👨‍💻 Autor

	Desenvolvido como parte dos estudos de **Programação Orientada a Objetos com Java**.

	---

	## 📄 Licença

	Este projeto é de uso educacional livre.
