# Powerborne Heroes — Marvel / Fabric 1.20.1

Projeto de análise e adaptação para Minecraft 1.20.1, mantendo apenas o conteúdo Marvel.

## Escopo
- Alvo: Minecraft 1.20.1 + Fabric.
- Manter heróis, trajes, acessórios, poderes, modelos, texturas e animações Marvel.
- Excluir conteúdo DC e referências associadas.
- Verificar dependências e compatibilidade antes de declarar a conversão concluída.
- Otimizar apenas após identificar gargalos reais; não remover recursos Marvel para obter ganhos artificiais.

## Estado inicial
- Fonte recebida: `powerborne-heroes-1.20.1-0.6.1.jar`.
- O arquivo contém `fabric.mod.json`, mas também contém `META-INF/mods.toml` com loader Forge (`lowcodefml`) e dependência Forge 47+.
- O manifesto Fabric declara Palladium >= 4.5.8. A presença desse manifesto, sozinha, não comprova compatibilidade Fabric.
- O JAR não contém classes Java (`.class`); é um pacote de dados/recursos.
- A licença declarada no JAR é `All rights reserved`. Por isso, os binários, texturas e demais recursos originais não serão republicados neste repositório público sem autorização do titular.

## Próximas etapas
1. Identificar quais dependências possuem builds Fabric para 1.20.1.
2. Auditar os arquivos de conteúdo e separar Marvel de DC sem apagar referências compartilhadas necessárias.
3. Adaptar metadados e estrutura somente quando a plataforma e as dependências suportarem.
4. Executar validações de JSON e testes de carregamento.
5. Publicar apenas arquivos originais/adaptações permitidas e documentar dependências externas.

## Aviso
Este repositório ainda não representa uma conversão funcional. A conversão só será considerada pronta depois de testes reais no Fabric 1.20.1.
