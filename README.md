# 🛒 Mini E-commerce em Java

Este projeto foi desenvolvido utilizando a linguagem **Java** e o **framework web Javalin** para criar uma interface web interativa.

O sistema é um **mini e-commerce**, desenvolvido para demonstrar os quatro pilares da **Programação Orientada a Objetos (POO)**:

- 💡 **Encapsulamento**  
- 💡 **Herança**  
- 💡 **Polimorfismo**  
- 💡 **Abstração**

---

## 🧩 Estrutura do Projeto

**Pacote principal:** `Models/Migrations`

### Classes Abstratas
- 📝 `Payment`

### Classes Concretas
- 👩‍💼 `Admin`  
- 🛍️ `Cart`  
- 👤 `Customer`  
- 💰 `PaymentBankSlip`  
- 💳 `PaymentCard`  
- 🎵 `Product`  
- 🧍‍♂️ `User`

---

## 🧱 Estrutura das Classes

- **👤 User**: atributos `id`, `name`, `email`. Base para `Admin` e `Customer`.  
- **👩‍💼 Admin**: cadastra produtos e adiciona ao banco.  
- **🛍️ Customer**: adiciona produtos ao carrinho e manipula o conteúdo.  
- **🎵 Product**: atributos `id`, `name`, `title`, `singer`, `price`, `category`.  
- **💳 Payment (Abstrata)**: atributos `id`, `value`, método abstrato `processPayment()`.  
- **💰 PaymentBankSlip**: pagamento via boleto.  
- **💳 PaymentCard**: pagamento via cartão.  
- **🧺 Cart**: atributos `array:products`, `total`, `description`, `createdIn`, `finishedIn`

---

## ⚙️ Conceitos de POO Aplicados

| Pilar | Implementação |
|-------|----------------|
| **Encapsulamento** | ✅ Atributos privados com getters e setters |
| **Herança** | ✅ Admin/Customer herdam de User; PaymentBankSlip/PaymentCard herdam de Payment |
| **Abstração** | ✅ Payment é abstrata |
| **Polimorfismo** | ✅ `processPayment()` implementado de formas diferentes nas subclasses |

---

## 🗄️ Banco de Dados (MySQL)

- Conexão usando **Singleton**, garantindo **uma única instância de conexão**.  
- Facilita o controle e melhora a performance do sistema.

---

## 🧰 DAOs / Repositories / Interfaces

- Cada entidade possui seu **DAO** com métodos:  
  - `findById`  
  - `findAll`  
  - `save`  
  - `update`  
  - `delete`  

- Interfaces e repositórios mantêm **separação de responsabilidades** e flexibilidade.

---

## 🪄 Como Executar o Projeto

### 🧾 Pré-requisitos
- ✅ Java 17+  
- ✅ Maven  
- ✅ MySQL  

### ⚡ Passo a passo
1. ✅ **Clonar o repositório:**  
   ```bash
   git clone https://github.com/seu-usuario/seu-repositorio.git
2. ✅ **Entrar na pasta do projeto:**
`cd nome-do-projeto`

3. ✅ **Configurar o banco de dados:**
- Criar o banco no MySQL
- Atualizar DatabaseConnection.java se necessário

4. ✅ **Instalar dependências:**
`mvn install`

6. ✅ **Executar aplicação:**
`mvn exec:java`

8. ✅ **Acessar no navegador:**
`http://localhost:7000`

# 🚀 Tecnologias Utilizadas
- Java 17+
- Javalin framework web
- MySQL
- Maven
- DAO & Repository Pattern
- Singleton

# 👩‍💻 Autora
Gabrielly Lopes Pontes
- 💬 Projeto desenvolvido para estudo e aplicação dos conceitos de POO em Java, com integração a banco de dados e interface web.


