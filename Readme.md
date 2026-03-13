## Compilation & Exécution

```bash
javac -d out src/main/java/expressionTree/*.java

java -cp out main.java.expressionTree.Main
```

## Exemple

| Postfixe            | Infixe (inorder)      | Résultat |
|---------------------|-----------------------|----------|
| `A B C * + D /`     | `A + B * C / D`       | –        |
| `3 5 9 + 2 * +`     | `3 + 5 + 9 * 2`       | 31       |
| `5 1 2 + 4 * + 3 -` | `5 + 1 + 2 * 4 - 3`   | 14       |
