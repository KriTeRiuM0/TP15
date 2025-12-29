# TP15 - API GraphQL avec Spring Boot

```graphql
query {
  whoAmI {
    name: "TP15 - GraphQL API"
    description: "L'alternative moderne à REST"
    superpower: "Demandez exactement ce dont vous avez besoin"
  }
}
```

---

## 🆚 GraphQL vs REST

| Aspect | REST | GraphQL |
|--------|------|---------|
| Endpoints | Multiples (`/users`, `/posts`) | Un seul (`/graphql`) |
| Données | Fixes par endpoint | Personnalisables |
| Over-fetching | Fréquent | Jamais |
| Under-fetching | Fréquent | Jamais |
| Typage | Optionnel | Obligatoire |

## 🏗️ Structure

```
src/main/
├── java/.../banqueservice/
│   ├── controllers/
│   │   └── CompteControllerGraphQL.java   # Resolvers
│   ├── entites/
│   │   ├── Compte.java
│   │   └── TypeCompte.java
│   └── repositories/
│       └── CompteRepository.java
│
└── resources/graphql/
    └── schema.graphqls                     # Schéma GraphQL
```

## 📜 Schéma GraphQL

```graphql
type Compte {
  id: ID!
  solde: Float!
  dateCreation: String
  type: TypeCompte!
}

enum TypeCompte {
  COURANT
  EPARGNE
}

type Query {
  allComptes: [Compte]
  compteById(id: ID!): Compte
  totalSolde: SoldeStats
}

type Mutation {
  saveCompte(compte: CompteInput!): Compte
}
```

## 🎮 Playground GraphiQL

Accès: **http://localhost:8080/graphiql**

### Query - Tous les comptes
```graphql
query {
  allComptes {
    id
    solde
    type
  }
}
```

### Mutation - Créer un compte
```graphql
mutation {
  saveCompte(compte: {solde: 5000, type: EPARGNE}) {
    id
    solde
  }
}
```

## 🚀 Lancement

```bash
mvn spring-boot:run
# GraphiQL: http://localhost:8080/graphiql
# Endpoint: http://localhost:8080/graphql
```

## 📸 Démonstration

| Action | Capture |
|--------|---------|
| Mutation: Ajouter | ![](img.png) |
| Query: Tous | ![](img_1.png) |
| Query: Par ID | ![](img_2.png) |
| Query: Paramètre | ![](img_3.png) |

---
*TP15 - GraphQL - Query what you need*