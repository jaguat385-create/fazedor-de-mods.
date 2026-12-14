# Projecto Borne — v0.1

Protótipo inicial para Minecraft Java 1.20.1 + Fabric.

## Escopo desta versão
- Registra o item visual **Lançador de Teias**.
- Adiciona o item à aba Ferramentas e Utilidades.
- Prepara a estrutura para efeitos visuais e sistemas de mobilidade em versões futuras.
- Não implementa disparos, projéteis, armas ou mecânicas de combate.
- Não inclui ainda os recursos originais do Powerborne; eles serão integrados apenas após seleção e validação dos arquivos autorizados.

## Ambiente
- Java 17
- Minecraft 1.20.1
- Fabric Loader 0.15.11+
- Fabric API 0.92.2+1.20.1

GeckoLib fica opcional nesta etapa. Será adicionada quando houver uma animação que realmente dependa dela. Palladium e KubeJS não são necessários para este protótipo.

## Compilar
Abra esta pasta como projeto Gradle em um ambiente com acesso às dependências Maven e execute:

```bash
gradle build
```

O JAR será gerado em `build/libs/`.

## Estado
Esta é a base-fonte v0.1, não um JAR já compilado ou testado dentro do Minecraft.