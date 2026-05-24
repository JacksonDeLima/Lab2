# Roteiro do Video

Este roteiro foi pensado para um video de ate 4 minutos.

## Abertura

Fala sugerida:

"Neste video eu vou apresentar o projeto completo do Desafio de Laboratorio II. O projeto foi dividido em quatro etapas, e em cada uma eu vou mostrar a execucao do programa e a execucao do validador."

## Compilacao

Comando:

```powershell
if (Test-Path out) { Remove-Item -Recurse -Force out }
New-Item -ItemType Directory -Path out | Out-Null
$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
```

Fala sugerida:

"Primeiro eu compilo todo o projeto Java. Esses comandos pegam todos os arquivos `.java` da pasta `src` e geram os arquivos compilados na pasta `out`."

## Etapa 1

Comandos:

```powershell
java -cp out Etapa1.PrincipalLabirinto
java -cp out Etapa1.ValidadorEtapa1EstudanteMRK
```

Fala sugerida:

"Na Etapa 1, eu desenvolvi um programa recursivo para resolver um labirinto. No arquivo, a letra `X` representa parede, o espaco representa caminho livre e a letra `D` representa o destino. O programa carrega o labirinto, procura uma entrada valida na borda e resolve o caminho usando recursao. Agora eu executo o validador para mostrar que a etapa atende ao que foi solicitado."

## Etapa 2

Comandos:

```powershell
java -cp out Etapa2.PrincipalCandidatos
java -cp out Etapa2.ValidadorEtapa2EstudanteMRK
```

Fala sugerida:

"Na Etapa 2, eu trabalhei com pesquisa e ordenacao usando a classe `Candidato`. O sistema mostra os candidatos ordenados por partido, por votos e por nome, e tambem demonstra o uso de estabilidade na ordenacao combinada. Depois disso, ele faz uma pesquisa binaria por nome. Em seguida eu executo o validador da etapa."

## Etapa 3

Comandos:

```powershell
java -cp out Etapa3.PrincipalEtapa3
java -cp out Etapa3.ValidadorEtapa3EstudanteMRK
```

Fala sugerida:

"Na Etapa 3, eu implementei estruturas de dados estaticas. A lista estatica possui um metodo recursivo para contar quantas vezes um elemento aparece, e a pilha estatica e usada para verificar se uma expressao tem parenteses agrupados corretamente. Agora eu mostro a execucao do validador."

## Etapa 4

Comandos:

```powershell
java -cp out Etapa4.PrincipalEtapa4
java -cp out Etapa4.ValidadorEtapa4MRK
```

Fala sugerida:

"Na Etapa 4, eu implementei uma pilha dinamica e uma fila dinamica utilizando nos encadeados. Aqui eu demonstro as operacoes principais, como empilhar, desempilhar, enfileirar, desenfileirar e consultar os elementos da estrutura. Depois eu executo o validador para confirmar o funcionamento da etapa."

## Encerramento

Fala sugerida:

"Com isso, eu concluo a apresentacao das quatro etapas do desafio. O projeto compila corretamente, executa as funcionalidades pedidas e os validadores mostram a nota maxima em todas as etapas."

## Ordem Rapida do Video

1. Mostrar a pasta do projeto.
2. Compilar o projeto.
3. Rodar Etapa 1 e o validador.
4. Rodar Etapa 2 e o validador.
5. Rodar Etapa 3 e o validador.
6. Rodar Etapa 4 e o validador.
7. Encerrar.

## Dica

Se quiser ganhar tempo no video, deixe o terminal em tela cheia e cole os comandos prontos um bloco por vez.
