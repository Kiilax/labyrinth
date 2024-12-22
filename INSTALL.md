# Instructions d'installation

Ce Projet s'execute en JAVA 21 (minimum) et utilise la librairie `javax.swing` pour l'interface graphique.

## Pour compiler le projet

```shell
javac -d bin -cp "src:lib/*" $(find src -name "*.java")
```

## Pour lancer le projet

```shell
java -cp "bin:lib/*" Main
```
