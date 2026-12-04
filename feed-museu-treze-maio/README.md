# Módulo de Notícias — Museu Treze de Maio

Aplicação desktop desenvolvida em **Java 21, JavaFX, Maven e MySQL**, destinada ao gerenciamento e à publicação de notícias do Museu Treze de Maio.

Entidades principais: **Usuário**, **Categoria** e **Notícia**.

---

## 1. Pré-requisitos

- JDK 21 ou superior.
- MySQL 8 ou superior.
- Não é necessário instalar o Maven: o projeto utiliza Maven Wrapper.

## 2. Preparação do banco de dados

O projeto disponibiliza dois scripts SQL, que devem ser executados nesta ordem.

### 2.1. Criar a estrutura

Execute `banco.sql` no MySQL Workbench ou pelo terminal:

```bash
mysql -u root -p < banco.sql
```

Esse script cria o banco `bdaula01` e as tabelas:

- `usuario`
- `categoria`
- `noticia`

### 2.2. Inserir os dados iniciais

Após criar a estrutura, execute `dados_iniciais.sql`:

```bash
mysql -u root -p bdaula01 < dados_iniciais.sql
```

Esse arquivo contém os dados de demonstração:

- Um usuário ADMIN;
- Um usuário EDITOR;
- Um usuário LEITOR;
- Cinco categorias;
- Três notícias demonstrativas.

As senhas dos usuários são armazenadas com hash BCrypt.

**Importante:** execute `dados_iniciais.sql` apenas uma vez em um banco recém-criado. A execução repetida pode provocar duplicação de registros ou conflito de chaves primárias.

### 2.3. Usuários para demonstração

| Perfil | E-mail | Senha |
|---|---|---|
| ADMIN | `admin@museu.com` | `admin123` |
| EDITOR | `editor@museu.com` | `editor123` |
| LEITOR | `leitor@museu.com` | `leitor123` |

Essas credenciais são destinadas exclusivamente ao ambiente acadêmico de demonstração.

Caso a aplicação seja iniciada com a tabela `usuario` vazia, o sistema cria automaticamente um administrador inicial (`admin@museu.com` / `admin123`).

## 3. Configuração da conexão com o banco

Antes de executar a aplicação, copie:

`src/main/resources/db.properties.example`

para:

`src/main/resources/db.properties`

Configure as credenciais locais do MySQL:

- `db.url`: endereço JDBC do banco;
- `db.user`: usuário do MySQL;
- `db.password`: senha do MySQL.

O arquivo `db.properties` contém credenciais locais e não deve ser enviado ao Git.

Opcionalmente, as variáveis de ambiente `DB_URL`, `DB_USER` e `DB_PASSWORD` podem sobrescrever as configurações do arquivo.

## 4. Executar a aplicação

Na pasta `feed-museu-treze-maio`, execute:

**Windows (PowerShell):**

```powershell
.\mvnw.cmd clean javafx:run
```

**macOS / Linux:**

```bash
./mvnw clean javafx:run
```

---

## 5. Estrutura do projeto

```text
src/main/java/com/example/firstapp/
├── MuseuApplication.java
├── Launcher.java
├── model/
│   ├── Entidade.java
│   ├── Usuario.java
│   ├── Categoria.java
│   └── Noticia.java
├── controller/
├── dao/
│   ├── Dao.java
│   ├── UsuarioDAO.java
│   ├── CategoriaDAO.java
│   └── NoticiaDAO.java
├── db/
│   └── Db.java
└── util/
    ├── Janela.java
    └── Sessao.java

src/main/resources/
├── db.properties.example
└── com/example/firstapp/view/
    └── arquivos FXML das telas

banco.sql
dados_iniciais.sql
```

---

## 6. Requisitos técnicos implementados

| Requisito | Situação |
|---|---|
| Java e JavaFX | Implementado |
| Maven | Implementado |
| Banco MySQL com acesso JDBC | Implementado |
| Uso de PreparedStatement | Implementado |
| Organização em camadas | Implementado |
| Senhas armazenadas com BCrypt | Implementado |
| Credenciais do banco externalizadas (RNF07) | Implementado |
| Encapsulamento | Implementado |
| Herança | Implementado |
| Polimorfismo | Implementado |
| Classes abstratas | Implementado |
| Interfaces | Implementado |

### Aplicação de POO

- **Classe abstrata `Entidade`:** concentra o atributo `id` compartilhado pelas entidades.
- **Herança:** `Usuario`, `Categoria` e `Noticia` estendem `Entidade`.
- **Polimorfismo:** as entidades implementam `getDescricao()` com comportamentos próprios.
- **Interface genérica `Dao<T>`:** define operações de inserção, atualização, exclusão e listagem, implementadas por `UsuarioDAO`, `CategoriaDAO` e `NoticiaDAO`.
- **Encapsulamento:** `Sessao` mantém o usuário autenticado como atributo privado e disponibiliza métodos de acesso, alteração e logout.

---

## 7. Funcionalidades implementadas

- Login e logout;
- Gerenciamento de usuários;
- Ativação e desativação de usuários;
- Edição dos próprios dados;
- Gerenciamento de categorias;
- Cadastro e edição de notícias;
- Notícias em rascunho, publicadas ou arquivadas;
- Associação de notícias a categorias e autores;
- Feed de notícias publicadas;
- Destaques, filtro por categoria e busca por palavra-chave;
- Visualização completa de notícias.

---

## 8. Pendências e melhorias identificadas

As seguintes funcionalidades ainda precisam de atenção:

1. **Auto-cadastro de leitores (RF01):** implementar uma tela pública de cadastro, garantindo que o novo usuário receba sempre o perfil LEITOR.
2. **Restrição de notícias por autor (RN05 e RNF06):** garantir que editores visualizem, editem e excluam somente as próprias notícias, aplicando as verificações na lógica da aplicação.
3. **Testes automatizados:** ampliar a cobertura com testes de unidade e integração.
4. **Documentação complementar:** concluir o diagrama do banco de dados e os demais documentos exigidos pelo trabalho.

As melhorias acima não devem ser confundidas com os requisitos de POO já implementados.

