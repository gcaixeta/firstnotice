# TODO

Atualizado em 2026-12-28.

## Onde estamos

Fluxo de abertura de claim: formulário → `POST /api/claim` → `ClaimService` → PostgreSQL.

Feito, ainda sem commit:

- [x] Dependência `quarkus-hibernate-validator`
- [x] Anotações de validação no `OpenClaimRequest`
- [x] `LocalDate` e `LocalTime` no lugar de `String`
- [x] Enums salvos como texto (`EnumType.STRING`)
- [x] `description` com até 4000 caracteres, no request e na coluna
- [x] `GreetingResourceIT` removido

## Próximos passos

- [ ] **O projeto não compila:** falta `import jakarta.validation.Valid;` no `ClaimResources`
      (no Neovim: `:JdtUpdateConfig`, depois `<leader>ca` em cima do `@Valid`)
- [ ] Usar `@NotNull @Valid` no parâmetro, pois `@Valid` ignora corpo nulo
- [ ] Adicionar `@Email` em `reporterEmail`
- [ ] Trocar `@NotNull` por `@NotBlank` em `policySearchValue` (hoje aceita texto vazio)
- [ ] Remover o `if (claim == null)`, que nunca acontece
- [ ] Remover o `GreetingResourceTest`: ele testa `/hello`, que não existe mais
- [ ] Escrever os testes abaixo

## Testes

Usar `@QuarkusTest` com chamadas HTTP; o Dev Services sobe o PostgreSQL (precisa do Podman).
Testar comportamento observável, não detalhes internos. O banco é compartilhado entre os
testes, e `@TestTransaction` não desfaz chamadas HTTP: não depender de contagens exatas.

Lista inicial, a revisar:

`POST /api/claim`, caminho feliz:

- [ ] Claim válida é aceita e devolvida com `id`
- [ ] Claim válida sem os campos opcionais (placas, motoristas, testemunha) é aceita
- [ ] Claim criada aparece no `GET /api/claim` com os mesmos dados

`POST /api/claim`, recusas com 400:

- [ ] Corpo `{}`
- [ ] Requisição sem corpo
- [ ] Campo obrigatório ausente ou em branco
- [ ] Email em formato inválido
- [ ] Data ou hora inválida (ex.: `"banana"`)
- [ ] Valor de enum desconhecido

Limite:

- [ ] `description` com 4000 caracteres é aceita; com 4001 é recusada

## Depois

- [ ] Responder 201 Created com o header `Location`
- [ ] Criar um `ClaimResponse` em vez de devolver a entidade
- [ ] Adicionar `status` e `createdAt`, definidos pelo servidor
- [ ] Limitar o tamanho dos outros textos (colunas são `varchar(255)`)
- [ ] Decidir se a data da perda pode ser futura
- [ ] Renomear para `ClaimResource` e `/api/claims`; `@Inject` sem `private`
- [ ] Autenticação e paginação no `GET`
- [ ] Voltar ao Quarkus 4 quando o plugin Gradle funcionar com o jdtls
      (na 4.0.2.1, a importação falha com `quarkusConditionalProdRuntimeClasspath not found`)
