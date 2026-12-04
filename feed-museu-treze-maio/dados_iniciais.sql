
/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

/*!40000 ALTER TABLE `categoria` DISABLE KEYS */;
INSERT INTO `categoria` (`id`, `nome`) VALUES (1,'Exposições');
INSERT INTO `categoria` (`id`, `nome`) VALUES (2,'Eventos');
INSERT INTO `categoria` (`id`, `nome`) VALUES (3,'Acervo');
INSERT INTO `categoria` (`id`, `nome`) VALUES (4,'Comunidade');
INSERT INTO `categoria` (`id`, `nome`) VALUES (5,'Oficinas');
/*!40000 ALTER TABLE `categoria` ENABLE KEYS */;

/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` (`id`, `nome`, `email`, `senha`, `perfil`, `ativo`) VALUES (1,'Administrador','admin@museu.com','$2a$10$UxlvJqwo2ugHXm1aGvRe2O1OcPuBOFVWVD72682fEIoZjOO0XJO1m','ADMIN',1);
INSERT INTO `usuario` (`id`, `nome`, `email`, `senha`, `perfil`, `ativo`) VALUES (2,'Editor de Teste','editor@museu.com','$2a$10$0wQkfhlcMohlxBsCx4ZBweLyytAO8tsFzM0ZopWVZ6WBFFFT.dxiW','EDITOR',1);
INSERT INTO `usuario` (`id`, `nome`, `email`, `senha`, `perfil`, `ativo`) VALUES (3,'Leitor de Teste','leitor@museu.com','$2a$10$T2F9gYfJffKUHMDnlvs1SOnobRARSYGqOir7vAw.B/Gz85r98uX1G','LEITOR',1);
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;

/*!40000 ALTER TABLE `noticia` DISABLE KEYS */;
INSERT INTO `noticia` (`id`, `titulo`, `resumo`, `texto`, `imagem_capa`, `categoria_id`, `autor_id`, `data_publicacao`, `situacao`, `destaque`) VALUES (1,'Memória e patrimônio: histórias da comunidade','Exemplo de publicação sobre a valorização da memória e do patrimônio cultural.','Este conteúdo integra os dados demonstrativos do sistema do Museu Treze de Maio. A publicação exemplifica como notícias sobre memória, patrimônio e identidade cultural podem ser organizadas e divulgadas pela plataforma.',NULL,1,2,'2026-12-04','PUBLICADA',0);
INSERT INTO `noticia` (`id`, `titulo`, `resumo`, `texto`, `imagem_capa`, `categoria_id`, `autor_id`, `data_publicacao`, `situacao`, `destaque`) VALUES (2,'Oficina de preservação da memória cultural','Exemplo de publicação sobre atividades educativas e preservação da memória cultural.','Este conteúdo demonstra a publicação de uma notícia relacionada a oficinas e atividades educativas. O sistema permite registrar informações, associar categorias e identificar o usuário responsável pela publicação.',NULL,5,2,'2026-12-04','PUBLICADA',0);
INSERT INTO `noticia` (`id`, `titulo`, `resumo`, `texto`, `imagem_capa`, `categoria_id`, `autor_id`, `data_publicacao`, `situacao`, `destaque`) VALUES (3,'Registros e documentação do acervo','Exemplo de registro sobre organização e documentação de acervos.','Este conteúdo demonstrativo apresenta uma notícia em situação de rascunho. Ele permite testar o cadastro, a edição e o fluxo de publicação de notícias no sistema.',NULL,3,2,NULL,'RASCUNHO',0);
/*!40000 ALTER TABLE `noticia` ENABLE KEYS */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

