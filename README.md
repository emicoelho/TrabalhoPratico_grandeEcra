# TrabalhoPratico_grandeEcra
Trabalho prático de Algoritmia e Programação e Programação Estruturada.

Objetivos: 
• Elaborar um programa que cumpra os pré-requisitos enumerados no enunciado. 
• Comentários no código-fonte são encorajados e alvo de avaliação. 
• Otimização é alvo de avaliação. 
• É obrigatório o programa executar (sem erros de compilação). 
• Deve ser usada linguagem Java para a resolução do presente projeto prático. 
• Devem ser utilizadas as funcionalidades apresentadas ao longo das aulas. 
• Programa deve ter em conta que, nem sempre o utilizador colocará inputs do tipo corretos. • O programa deve recorrer à leitura de ficheiros .csv e .txt disponibilizados juntamente com o  enunciado. 
• Os menus devem repetir até que o utilizador escolha a opção de saída. 
• Deve ser entregue na tarefa do Microsoft Teams, numa pasta zipada com o nome: PE_nomeAluno

CONTEXTUALIZAÇÃO 
Após terminar o curso de Software Developer, foi contactado pela cadeia de cinemas GrandeEcrã ©, que pretende  modernizar a consulta e análise das suas vendas, assim como a experiência dos seus espectadores. 
Deverá desenvolver uma aplicação de consola que disponibilize uma área administrativa e uma área de cliente. O cinema  possui três salas: Mar, Terra e Sol, cada uma com uma capacidade diferente. 
O projeto será acompanhado pelos seguintes ficheiros: 
Ficheiros CSV 
Ficheiros CSV e TXT
GrandeEcra_AdminLogin.csv 
Sala_Mar.csv
GrandeEcra_Bilhetes.csv 
Sala_Terra.csv
GrandeEcra_Filmes.csv 
Sala_Sol.csv
GrandeEcra_Quiz.csv 
GrandeEcra_Cartaz.txt
GrandeEcra_Copyright.txt

_______________________________________________________________________________________________________________ 
FICHEIROS DE DADOS 
Os ficheiros CSV utilizam o ponto e vírgula (;) como separador e o ponto como separador decimal. Os ficheiros de  bilhetes, filmes e quiz incluem cabeçalho, os de autenticação e ocupação não incluem cabeçalho. As datas seguem o  formato AAAA-MM-DD e as horas HH:mm. 
1. GrandeEcra_Bilhetes.csv 
Contém o histórico de bilhetes vendidos. Cada linha corresponde a um bilhete individual para uma sessão. idBilhete;idCliente;nomeCliente;contacto;email;filme;sala;data;hora;tipoBilhete;valor 
• idBilhete – identificador único do bilhete. 
• idCliente, nomeCliente, contacto, email – identificação e contactos do cliente. Um cliente pode ter vários bilhetes. • filme – título do filme exibido; sala – Mar, Terra ou Sol. 
• data, hora – data e hora de início da sessão. A combinação sala, data e hora identifica uma sessão; todos os seus  bilhetes têm o mesmo filme. 
• tipoBilhete – categoria do bilhete (ex.: NORMAL, ESTUDANTE, SENIOR). 
• valor – montante efetivamente pago pelo bilhete, em euros. 
Exemplo (uma linha por bilhete): 
B001;1;Ivone Costa;910000001;ivone@example.com;Interstellar;Mar;2026-12-01;18:00;NORMAL;8.50 B002;2;Joaquim Alberto;910000002;quim@example.com;Interstellar;Mar;2026-12-01;18:00;ESTUDANTE;6.50 
2. GrandeEcra_Filmes.csv 
Contém o catálogo de filmes utilizado nas pesquisas e recomendações. 
idFilme;titulo;genero;realizador;ano;duracao;idadeMinima;classificacao 
• idFilme – identificador único; titulo – nome do filme. 
• genero – género cinematográfico principal; realizador – nome do realizador. 
• ano – ano de lançamento; duracao – duração em minutos. 
• idadeMinima – idade mínima para assistir ao filme; classificacao – avaliação de 0 a 10 atribuída pelo cinema. Exemplo: 
F001;Interstellar;Ficcao Cientifica;Christopher Nolan;2014;169;12;8.7 
F002;Shrek;Animacao;Andrew Adamson e Vicky Jenson;2001;90;6;7.9 
3. GrandeEcra_AdminLogin.csv 
Contém os dados de acesso à área administrativa. Cada linha contém um username e a respetiva password, sem  cabeçalho. 
admin;grande2026 
gerente;cinema123 
4. GrandeEcra_Quiz.csv 
Contém perguntas sobre filmes, atores, realizadores, personagens e cultura cinematográfica. Cada pergunta tem quatro  opções e apenas uma resposta correta, identificada por um número de 1 a 4. O ficheiro contém pelo menos 20  perguntas distintas. 
pergunta;opcao1;opcao2;opcao3;opcao4;resposta 
Quem realizou Interstellar?;Steven Spielberg;Christopher Nolan;James Cameron;Peter Jackson;2 
5. Sala_Mar.csv, Sala_Terra.csv e Sala_Sol.csv 
Cada ficheiro contém uma matriz de ocupação: cada linha corresponde a uma fila e cada coluna a um lugar. O valor 0  representa um lugar disponível e 1 representa um lugar ocupado. Não existem cabeçalhos. 
Sala 
Filas 
Lugares por fila 
Lotação
Mar: 6, 8, 48
Terra: 10, 12, 120
Sol: 12, 16, 192

Exemplo: Sala_Mar.csv 
0;0;0;1;1;0;0;0 
0;1;1;1;0;0;0;0 
0;0;0;0;0;0;1;1 
0;0;1;1;1;0;0;0 
0;0;0;0;0;0;0;0 
1;1;0;0;0;0;0;0 
6. GrandeEcra_Cartaz.txt e GrandeEcra_Copyright.txt 
O primeiro ficheiro contém o cartaz cinematográfico em ASCII Art. O segundo contém os créditos do programa, que  deverão ser personalizados pelo formando.

_______________________________________________________________________________________________________________ 
INDEPENDÊNCIA DOS DADOS 
O histórico de vendas é utilizado exclusivamente para consulta e estatísticas. As reservas e o reset de lotação afetam  apenas o CSV da sala selecionada. Não é necessário registar novas vendas nem associar reservas a clientes, filmes ou  sessões no histórico. As restantes funcionalidades não alteram os ficheiros de dados. 
FUNCIONAMENTO INICIAL DO PROGRAMA 
No início da execução, o programa deve perguntar ao utilizador qual o tipo de acesso pretendido. 
=========== GRANDEECRA =========== 
Grandes histórias merecem um grande ecrã. 
1 - ADMIN 
2 - CLIENTE 
0 - SAIR 
================================== 
Se o utilizador selecionar ADMIN, solicitar username e password e validar o par de credenciais no ficheiro  GrandeEcra_AdminLogin.csv. Em caso de erro, apresentar uma mensagem e regressar ao menu inicial. 
O CLIENTE acede diretamente ao respetivo menu. A opção 0 de cada submenu regressa ao menu inicial. Apenas a opção 0 do menu inicial termina o programa. 
MENU ADMIN 
1 - Consultar ficheiros 
2 - Estatisticas gerais de vendas 
3 - Receita por sala 
4 - Receita por filme 
5 - Top 3 filmes com maior receita 
6 - Resetar lotacao de uma sala 
0 - Voltar

_______________________________________________________________________________________________________________ 
1. Consultar ficheiros 
Apresentar um submenu com os nove ficheiros do projeto e permitir selecionar um deles. Imprimir o conteúdo integral  do ficheiro escolhido, incluindo o cabeçalho quando existir. O ficheiro de autenticação é exclusivamente de consulta  ADMIN, no contexto deste exercício. 
2. Estatísticas gerais de vendas 
A partir do histórico de bilhetes, calcular e imprimir o número total de bilhetes vendidos, a receita total e o valor médio  por bilhete. Se não existirem bilhetes, apresentar zero nos três indicadores. 
Exemplo de impressão: 
Total de bilhetes vendidos: 120 
Receita total: 960.00 EUR 
Valor medio por bilhete: 8.00 EUR 
3. Receita por sala 
Para cada uma das três salas, apresentar o número de bilhetes vendidos e o valor total faturado. Incluir salas sem  vendas, com valores a zero. 
4. Receita por filme 
Solicitar o título de um filme e apresentar a quantidade de bilhetes vendidos e a receita total associada ao filme. Caso  não existam vendas para o título introduzido, informar o utilizador. 
5. Top 3 filmes com maior receita 
Calcular a receita total de cada filme e apresentar os três filmes com maior faturação, por ordem decrescente. Para cada  filme, imprimir o título, número de bilhetes vendidos e receita total. Em caso de empate, ordenar pelo título (ordem  alfabética). Se existirem menos de três filmes com vendas, apresentar apenas os existentes. 
Exemplo de impressão: 
***** TOP 3 FILMES COM MAIOR RECEITA ***** 
1. Interstellar | 120 bilhetes | 960.00 EUR 
2. Inception | 100 bilhetes | 850.00 EUR 
3. Shrek | 90 bilhetes | 630.00 EUR
   
6. Resetar lotação de uma sala 
Solicitar ao administrador a sala cuja ocupação pretende repor e pedir confirmação antes de efetuar a operação. • Ler a matriz do ficheiro correspondente à sala selecionada. 
• Colocar todos os seus elementos a 0, mantendo as dimensões originais. 
• Guardar a matriz no mesmo ficheiro CSV, substituindo a ocupação anterior. 
• Apresentar a quantidade de lugares libertados e uma mensagem de sucesso. Se a operação não for confirmada, não  alterar o ficheiro. 
Exemplo de impressão: 
> 1 – Mar | 2 – Terra | 3 – Sol 
> Sala a resetar: 1 
> Confirma a reposicao da lotacao? (S/N): S 
12 lugares libertados. 
Sala Mar: 48 lugares disponiveis de 48. 
A operação não altera o histórico de vendas nem as outras salas.

_______________________________________________________________________________________________________________ 
MENU CLIENTE 
1 - Novo registo 
2 - Consultar cartaz cinematografico 
3 - Pesquisar filmes 
4 - Visualizar mapa de uma sala 
5 - Reservar bilhetes 
6 - Recomendar filmes 
7 - Quiz cinematografico 
0 - Voltar 
1. Novo registo 
Simular o registo de um novo cliente. Solicitar nome, contacto telefónico e email. Apresentar a mensagem “Cliente  inserido com sucesso” e os dados introduzidos. Não é necessário guardar a informação em ficheiro. 
2. Consultar cartaz cinematográfico 
Ler e imprimir integralmente na consola o conteúdo do ficheiro GrandeEcra_Cartaz.txt, preservando os espaços, as  mudanças de linha e o alinhamento da representação ASCII Art. 
3. Pesquisar filmes 
Solicitar um género cinematográfico e listar os filmes correspondentes, apresentando título, realizador, ano, duração,  idade mínima e classificação. A pesquisa deve ignorar diferenças entre maiúsculas e minúsculas. Se não forem  encontrados filmes, informar o utilizador.
5. Visualizar mapa de uma sala 
Permitir selecionar uma das três salas. Ler a matriz de ocupação do respetivo CSV e apresentar o mapa, identificando as  filas por letras (A, B, C, …) e os lugares por números, a partir de 1. Usar O para lugares disponíveis e X para lugares  ocupados. Apresentar ainda a lotação total, lugares livres, lugares ocupados e taxa de ocupação atual. 
Exemplo de impressão: 
 SALA MAR 
 ECRA 
 ================= 
 1 2 3 4 5 6 7 8 
 A O O O X X O O O 
 B O X X X O O O O 
 C O O O O O O X X 
 D O O X X X O O O 
 E O O O O O O O O 
 F X X O O O O O O 
O - Disponivel | X - Ocupado 
Lotacao: 48 | Disponiveis: 36 | Ocupados: 12 
Taxa de ocupacao: 25.00% 
6. Reservar bilhetes 
Permitir ao cliente reservar um ou vários lugares numa das três salas. O programa deve ler a matriz atual da sala e  apresentar o mapa de ocupação antes de solicitar os lugares. 
• Solicitar a quantidade de bilhetes, que deve ser positiva e não superior ao número de lugares livres. Se a sala estiver  cheia, informar o cliente e regressar ao menu. 
• Para cada bilhete, solicitar a fila (letra) e o número do lugar. Validar as coordenadas e verificar se o lugar está  disponível, incluindo os já escolhidos nesta reserva. 
• Se o lugar for inválido ou estiver ocupado, apresentar uma mensagem e repetir a seleção desse lugar. • Depois de selecionados todos os lugares, atualizar a matriz, colocando os respetivos elementos a 1, e guardar no  mesmo ficheiro CSV. 
• Apresentar a sala, os lugares reservados e a quantidade total. A reserva deve permanecer guardada após terminar o  programa. 
Exemplo de impressão: 
> Sala: Mar 
> Quantidade de bilhetes: 2 
> Fila: E | Lugar: 4 
Lugar selecionado. 
> Fila: E | Lugar: 4 
Lugar indisponivel. Escolha outro lugar. 
> Fila: E | Lugar: 5 
***** RESERVA CONCLUIDA ***** 
Sala Mar | Lugares: E4, E5 | Total: 2

_______________________________________________________________________________________________________________  
6. Recomendar filmes 
Solicitar a idade do cliente, o género preferido, o tempo disponível em minutos e o ano mínimo de lançamento  pretendido. Avaliar cada filme do catálogo de acordo com os seguintes critérios: 
Critério 
Pontuação
Corresponde ao género preferido: +30
Duração inferior ou igual ao tempo disponível: +20
Ano igual ou superior ao ano mínimo pretendido: +10
Classificação igual ou superior a 8: +20
Classificação igual ou superior a 9: +10 adicionais
Idade inferior à idade mínima do filme 
Excluir filme

Apresentar os três filmes elegíveis com maior pontuação, indicando título, género, duração, classificação e pontos  obtidos. Em caso de empate, priorizar a classificação do filme e, persistindo o empate, o título por ordem alfabética. Se  existirem menos de três filmes elegíveis, apresentar apenas os existentes; se não existir nenhum, informar o cliente. A  duração e o ano são critérios de pontuação, não de exclusão.

_______________________________________________________________________________________________________________  
7. Quiz cinematográfico 
Implementar um quiz de escolha múltipla, utilizando o ficheiro GrandeEcra_Quiz.csv. O utilizador deve selecionar uma  das três modalidades: 
Opção 
Modalidade 
N.º de questões
1 
Curta-Metragem 
5
2 
Longa-Metragem 
10
3 
Saga Completa 
20
• Selecionar aleatoriamente a quantidade de perguntas correspondente à modalidade, sem repetir perguntas no  mesmo jogo. 
• Apresentar cada pergunta com quatro opções de resposta, numeradas de 1 a 4. Validar a resposta antes de a  contabilizar. 
• Indicar se a resposta está correta; caso contrário, apresentar a resposta correta. 
• No final, apresentar o número de respostas corretas e incorretas, a percentagem de sucesso e a classificação de  acordo com a tabela seguinte.
Percentagem de respostas corretas 
Classificação
0% a menos de 25% 
Só veio pelas pipocas
25% a menos de 50% 
Só vê ao domingo à tarde
50% a menos de 75% 
Cinéfilo de bancada
75% a menos de 100% 
Spielberg da freguesia
100% 
Óscar de Ouro

Exemplo de impressão: 
***** QUIZ CINEMATOGRAFICO - CURTA-METRAGEM ***** 
Pergunta 1 de 5: Quem realizou Interstellar? 
1. Steven Spielberg 
2. Christopher Nolan 
3. James Cameron 
4. Peter Jackson 
> Resposta: 2 
Resposta correta! 
... 
***** QUIZ TERMINADO ***** 
Corretas: 4/5 | Incorretas: 1/5 
Percentagem de sucesso: 80% 
Classificacao: Spielberg da freguesia

_______________________________________________________________________________________________________________
SAÍDA DO PROGRAMA
Assim que o utilizador encerre o programa, deve imprimir na consola o ficheiro de Copyright. Altere o ficheiro para ficar  com os créditos atribuídos a si. Pode e deve escolher outra moldura. 
(Exemplo Site Molduras ASCII: https://www.asciiart.eu/art-and-design/borders) 


Assim que o utilizador encerre o programa, deve imprimir na consola o ficheiro de Copyright. Altere o ficheiro para ficar  com os créditos atribuídos a si. Pode e deve escolher outra moldura. 
(Exemplo Site Molduras ASCII: https://www.asciiart.eu/art-and-design/borders) 
