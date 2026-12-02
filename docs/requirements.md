# Requisitos — Módulo de Notícias do Museu Treze de Maio

## 1. Perfis

| Perfil | Descrição |
|---|---|
| Visitante | Não autenticado. Só pode se cadastrar como leitor e fazer login. |
| Leitor | Comunidade e pesquisadores. Acompanha o feed. |
| Editor | Equipe do museu. Cadastra, edita, publica e arquiva as próprias notícias. |
| Administrador | Gerencia usuários e categorias. Pode gerenciar todas as notícias. |

## 2. Regras de negócio

| ID | Regra |
|---|---|
| RN01 | O e-mail é único no sistema. |
| RN02 | O auto-cadastro cria sempre um Leitor. Editor e Administrador só são atribuídos por um administrador. |
| RN03 | Usuário inativo não consegue fazer login. |
| RN04 | O feed exige usuário autenticado. |
| RN05 | O editor gerencia apenas as próprias notícias. O administrador gerencia todas. |
| RN06 | Campos obrigatórios da notícia: título, resumo, texto e categoria. A capa é opcional. |
| RN07 | A data de publicação é gravada quando a notícia passa para Publicada. |
| RN08 | Somente notícias Publicadas aparecem no feed e podem ser destaque. |
| RN09 | Categoria com notícias associadas não pode ser excluída. |

## 3. Requisitos funcionais

### 3.1 Usuários e autenticação

| ID | Requisito |
|---|---|
| RF01 | O visitante pode se cadastrar como leitor, informando nome, e-mail e senha. |
| RF02 | O administrador pode cadastrar e editar usuários de qualquer perfil (nome, e-mail, senha e perfil). |
| RF03 | O sistema permite login com e-mail e senha, e logout. |
| RF04 | O usuário pode consultar e editar os próprios dados. |
| RF05 | O administrador pode ativar e desativar usuários. |
| RF06 | O sistema restringe telas e operações conforme o perfil do usuário. |
| RF07 | O sistema disponibiliza um administrador inicial, criado por código, que cadastra os demais usuários. |

### 3.2 Notícias

| ID | Requisito |
|---|---|
| RF08 | Editor e administrador podem cadastrar e editar notícias com título, resumo, texto, imagem de capa e categoria. |
| RF09 | O sistema registra como autor o usuário que cadastrou a notícia. |
| RF10 | A notícia tem situação rascunho, publicada ou arquivada, e o editor pode alterá-la. |
| RF11 | O sistema registra a data de publicação ao publicar. |
| RF12 | Editor e administrador podem marcar e desmarcar notícias como destaque. |

### 3.3 Categorias

| ID | Requisito |
|---|---|
| RF13 | O administrador pode cadastrar, editar e excluir categorias. |
| RF14 | Toda notícia pertence a uma categoria. |

### 3.4 Feed

| ID | Requisito |
|---|---|
| RF15 | O feed lista as notícias publicadas, da mais recente para a mais antiga. |
| RF16 | Os destaques aparecem no topo do feed. |
| RF17 | O usuário pode filtrar o feed por categoria. |
| RF18 | O usuário pode buscar notícias por palavra-chave. |
| RF19 | O usuário pode visualizar a notícia completa. |

## 4. Requisitos não funcionais

### 4.1 Tecnologia

| ID | Requisito |
|---|---|
| RNF01 | Desenvolvimento exclusivamente em Java, com interface em JavaFX (telas FXML). |
| RNF02 | Maven como gerenciador de dependências. |
| RNF03 | Banco de dados MySQL, acessado via JDBC. |
| RNF04 | Consultas com valores do usuário devem usar `PreparedStatement`. |

### 4.2 Segurança

| ID | Requisito |
|---|---|
| RNF05 | Senhas armazenadas com hash, nunca em texto puro. |
| RNF06 | O controle de acesso por perfil deve ser aplicado na lógica da aplicação, e não apenas escondendo botões. |
| RNF07 | Credenciais do banco em arquivo de configuração fora do código, com arquivo de exemplo no repositório. |

### 4.3 Arquitetura

| ID | Requisito |
|---|---|
| RNF08 | Organização em camadas: model, controller, view e acesso a dados. |
| RNF09 | Aplicação de POO: encapsulamento, herança, polimorfismo, classes abstratas e interfaces onde fizer sentido. |
| RNF10 | Falhas de acesso ao banco devem ser informadas ao usuário, sem encerrar a aplicação. |


