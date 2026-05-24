# Lab2

Projeto do Desafio de Laboratorio II dividido em 4 etapas:

- Etapa 1: labirinto resolvido com recursao.
- Etapa 2: pesquisa e ordenacao sobre objetos `Candidato`.
- Etapa 3: estruturas de dados estaticas.
- Etapa 4: pilha e fila dinamicas com nos encadeados.

## Compilar

No PowerShell, dentro da pasta do projeto:

```powershell
if (Test-Path out) { Remove-Item -Recurse -Force out }
New-Item -ItemType Directory -Path out | Out-Null
$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
```

## Executar

```powershell
java -cp out Etapa1.PrincipalLabirinto
java -cp out Etapa2.PrincipalCandidatos
java -cp out Etapa3.PrincipalEtapa3
java -cp out Etapa4.PrincipalEtapa4
```

## Rodar os validadores

```powershell
java -cp out Etapa1.ValidadorEtapa1EstudanteMRK
java -cp out Etapa2.ValidadorEtapa2EstudanteMRK
java -cp out Etapa3.ValidadorEtapa3EstudanteMRK
java -cp out Etapa4.ValidadorEtapa4MRK
```

## Jars executaveis

Os jars gerados ficam em `dist`:

```powershell
java -jar dist\Etapa1.jar
java -jar dist\Etapa2.jar
java -jar dist\Etapa3.jar
java -jar dist\Etapa4.jar
```

## Checklist para o video

- Mostrar a compilacao do projeto.
- Executar as 4 etapas.
- Rodar os 4 validadores mostrando as notas.
- Narrar rapidamente o que cada etapa faz.
