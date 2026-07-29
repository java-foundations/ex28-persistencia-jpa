# Exercício 28 — Persistência com JPA

## Objetivo

Guardar produtos em H2 usando JPA.

## TODO

- Criar entidade `ProductEntity`.
- Usar `@Entity`.
- Usar `@Id`.
- Usar `@GeneratedValue`.
- Criar `ProductRepository`.
- `ProductRepository` deve estender `JpaRepository`.
- Guardar produtos em H2.

## Critérios avaliados pelos testes

- Entidade tem anotações JPA.
- Repository estende `JpaRepository`.
- Produto é persistido em H2.
- Produto pode ser lido por id.

## Como testar localmente

```bash
mvn test
```

## Como usar no GitHub

1. Criar repositório template com este conteúdo.
2. O formando cria um repositório a partir do template.
3. O formando resolve os `TODOs`.
4. O formando faz commit/push.
5. O GitHub Actions executa `mvn test`.
