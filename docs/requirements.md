# **1. Requisitos funcionais**

Os requisitos funcionais descrevem as operações que os usuários poderão realizar no módulo de notícias.

## **1.1. Gerenciamento de usuários e autenticação**

| ID   | Requisito funcional                                                                                                        | Prioridade  |
| ---- | -------------------------------------------------------------------------------------------------------------------------- | ----------- |
| RF01 | O sistema deve permitir o cadastro de usuários com nome, e-mail, senha e perfil de acesso.                                 | Obrigatório |
| RF02 | O sistema deve permitir que usuários cadastrados realizem login utilizando e-mail e senha.                                 | Obrigatório |
| RF03 | O sistema deve permitir que usuários autenticados realizem logout.                                                         | Obrigatório |
| RF04 | O sistema deve permitir que o usuário consulte e edite seus próprios dados cadastrais.                                     | Obrigatório |
| RF05 | O sistema deve permitir que administradores cadastrem, consultem e gerenciem os usuários.                                  | Obrigatório |
| RF06 | O sistema deve permitir que administradores ativem e desativem contas de usuários.                                         | Obrigatório |
| RF07 | O sistema deve permitir a atribuição de perfis de acesso aos usuários, diferenciando administradores, editores e leitores. | Obrigatório |
| RF08 | O sistema deve restringir as funcionalidades disponíveis conforme o perfil de acesso do usuário.                           | Obrigatório |

## **1.2. Gerenciamento de notícias**

| ID   | Requisito funcional                                                                                                         | Prioridade  |
| ---- | --------------------------------------------------------------------------------------------------------------------------- | ----------- |
| RF09 | O sistema deve permitir que usuários com perfil de editor cadastrem notícias.                                               | Obrigatório |
| RF10 | O sistema deve permitir a edição de notícias cadastradas por usuários autorizados.                                          | Obrigatório |
| RF11 | O sistema deve permitir que editores definam o título, resumo, conteúdo textual, imagem de capa e categoria de uma notícia. | Obrigatório |
| RF12 | O sistema deve registrar o autor responsável pelo cadastro de cada notícia.                                                 | Obrigatório |
| RF13 | O sistema deve registrar a data de publicação das notícias.                                                                 | Obrigatório |
| RF14 | O sistema deve permitir que editores alterem a situação de uma notícia para rascunho, publicada ou arquivada.               | Obrigatório |
| RF15 | O sistema deve permitir que editores publiquem notícias cadastradas como rascunho.                                          | Obrigatório |
| RF16 | O sistema deve permitir que notícias publicadas sejam arquivadas.                                                           | Obrigatório |
| RF17 | O sistema deve permitir que usuários autorizados marquem e desmarquem notícias como destaque.                               | Obrigatório |

## **1.3. Gerenciamento de categorias**

| ID   | Requisito funcional                                                                          | Prioridade  |
| ---- | -------------------------------------------------------------------------------------------- | ----------- |
| RF18 | O sistema deve permitir que administradores cadastrem categorias de notícias.                | Obrigatório |
| RF19 | O sistema deve permitir que administradores consultem e gerenciem as categorias cadastradas. | Obrigatório |
| RF20 | O sistema deve permitir a associação de uma categoria a cada notícia cadastrada.             | Obrigatório |

Exemplos de categorias: exposições, eventos, acervo, comunidade e oficinas.

## **1.4. Feed e consulta de notícias**

| ID   | Requisito funcional                                                                                       | Prioridade  |
| ---- | --------------------------------------------------------------------------------------------------------- | ----------- |
| RF21 | O sistema deve disponibilizar um feed contendo as notícias publicadas.                                    | Obrigatório |
| RF22 | O sistema deve ordenar as notícias do feed da mais recente para a mais antiga.                            | Obrigatório |
| RF23 | O sistema deve exibir os destaques no topo do feed.                                                       | Obrigatório |
| RF24 | O sistema deve permitir que usuários filtrem as notícias por categoria.                                   | Obrigatório |
| RF25 | O sistema deve permitir a busca de notícias por palavras-chave.                                           | Obrigatório |
| RF26 | O sistema deve permitir que usuários visualizem o conteúdo completo de uma notícia.                       | Obrigatório |
| RF27 | O sistema deve impedir que notícias em rascunho ou arquivadas sejam exibidas no feed público de notícias. | Obrigatório |

# **2. Requisitos não funcionais**

Os requisitos não funcionais estabelecem as tecnologias obrigatórias, os padrões de desenvolvimento e as características esperadas do sistema.

## **2.1. Requisitos tecnológicos**

| ID    | Requisito não funcional                                                                                                                                     |
| ----- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| RNF01 | O sistema deve ser desenvolvido exclusivamente utilizando a linguagem de programação Java.                                                                  |
| RNF02 | A interface gráfica deve ser desenvolvida utilizando JavaFX.                                                                                                |
| RNF03 | Os arquivos de interface gráfica devem utilizar o formato FXML.                                                                                             |
| RNF04 | O projeto deve utilizar Maven para gerenciamento de dependências e organização da construção da aplicação.                                                  |
| RNF05 | O sistema deve utilizar MySQL como sistema gerenciador de banco de dados.                                                                                   |
| RNF06 | O acesso ao banco de dados deve ser realizado utilizando JDBC.                                                                                              |
| RNF07 | As operações SQL que recebem valores fornecidos pelos usuários devem utilizar `PreparedStatement`, evitando a concatenação direta de valores nas consultas. |

## **2.2. Segurança**

| ID    | Requisito não funcional                                                                                                             |
| ----- | ----------------------------------------------------------------------------------------------------------------------------------- |
| RNF08 | As senhas dos usuários devem ser armazenadas utilizando algoritmos seguros de hash, nunca em texto puro.                            |
| RNF09 | O sistema deve impedir o acesso de usuários não autenticados às funcionalidades que exigem autenticação.                            |
| RNF10 | O sistema deve aplicar controle de acesso baseado nos perfis de usuário, impedindo que usuários realizem operações não autorizadas. |
| RNF11 | As credenciais de conexão com o banco de dados devem ser armazenadas fora do código-fonte.                                          |
| RNF12 | O repositório deve conter um arquivo de exemplo de configuração, sem expor credenciais reais de acesso ao banco.                    |

## **2.3. Arquitetura e qualidade do código**

| ID    | Requisito não funcional                                                                                                                                        |
| ----- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| RNF13 | O sistema deve apresentar uma organização em camadas, separando, no mínimo, classes de domínio, controladores de tela, interfaces gráficas e acesso aos dados. |
| RNF14 | O código deve aplicar os princípios de Programação Orientada a Objetos, incluindo encapsulamento, herança quando necessária e polimorfismo quando aplicável.   |
| RNF15 | O projeto deve utilizar interfaces e classes abstratas quando fizer sentido para a estrutura da aplicação.                                                     |
| RNF16 | O código-fonte deve apresentar organização, legibilidade e facilidade de manutenção.                                                                           |
| RNF17 | A arquitetura deve permitir futuras expansões das funcionalidades do módulo sem exigir alterações significativas em toda a aplicação.                          |

## **2.4. Documentação e entrega**

| ID    | Requisito não funcional                                                                                                                               |
| ----- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| RNF18 | O código-fonte do projeto deve ser disponibilizado em um repositório público no GitHub.                                                               |
| RNF19 | O repositório deve conter o código-fonte, o arquivo `pom.xml`, as telas FXML e os scripts SQL necessários à execução do sistema.                      |
| RNF20 | O repositório deve possuir um README contendo instruções para configuração, preparação do banco de dados e execução da aplicação.                     |
| RNF21 | Os scripts SQL devem permitir a criação das tabelas e a inserção de dados iniciais para testes, incluindo usuários, categorias e notícias de exemplo. |

# **3. Observações importantes para o ERS**

Alguns pontos merecem atenção durante a elaboração da especificação.

**1. Diferenciar cadastro de usuário e gerenciamento de usuários**

O cadastro de usuários não significa que qualquer pessoa poderá criar uma conta de administrador ou editor. Uma decisão coerente seria permitir o cadastro público de leitores e deixar a criação ou alteração de perfis administrativos sob responsabilidade do administrador.

**2. Definir as permissões de cada perfil**

Uma matriz de permissões ajuda a orientar tanto os casos de uso quanto a implementação:

| Funcionalidade               | Administrador | Editor | Leitor |
| ---------------------------- | ------------- | ------ | ------ |
| Gerenciar usuários           | Sim           | Não    | Não    |
| Gerenciar categorias         | Sim           | Não    | Não    |
| Cadastrar notícias           | Sim\*         | Sim    | Não    |
| Editar notícias              | Sim\*         | Sim\*  | Não    |
| Publicar notícias            | Sim\*         | Sim    | Não    |
| Arquivar notícias            | Sim\*         | Sim\*  | Não    |
| Consultar feed               | Sim           | Sim    | Sim    |
| Filtrar e pesquisar notícias | Sim           | Sim    | Sim    |
| Visualizar notícia completa  | Sim           | Sim    | Sim    |
| Editar dados próprios        | Sim           | Sim    | Sim    |

 As permissões de administradores sobre notícias e as regras de edição de notícias de outros autores precisam ser definidas pela equipe. O enunciado não detalha essas regras.

**3. Definir melhor alguns comportamentos**

O enunciado não especifica alguns detalhes que podem ser formalizados na ERS:

- Se o e-mail deve ser único no cadastro de usuários.
- Quais campos de uma notícia são obrigatórios.
- Se notícias publicadas podem ser editadas.
- Se notícias arquivadas podem voltar a ser publicadas.
- Se categorias podem ser excluídas quando possuem notícias associadas.
- Se o leitor precisa estar autenticado para acessar o feed.

Esses pontos são decisões de projeto, não exigências expressas do enunciado.

**4. Não confundir requisitos não funcionais com funcionalidades**

Por exemplo, armazenar senhas com hash é um requisito de segurança, portanto não funcional. Já permitir que o usuário realize login é uma funcionalidade, portanto requisito funcional.

## **4. Resumo**

# **27**

**Requisitos funcionais**

Autenticação, usuários, notícias, categorias e feed.

# **21**

**Requisitos não funcionais**

Tecnologias, segurança, arquitetura e documentação.

**Total: 48 requisitos identificados.**