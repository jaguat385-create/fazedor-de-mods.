# Projecto Borne v0.3.0

Minecraft Java 1.20.1 · Fabric · Java 17

## Sistemas implementados
- Lançador de teia que fixa o ponto de ancoragem no bloco atingido.
- Corda desenhada como linha contínua no render do mundo. **Não usa partículas para representar a teia.**
- Física inicial de balanço com comprimento de corda, correção do raio e impulso tangencial.
- Soltar o botão libera a corda e toca o som de soltura.
- Sentido-aranha: agachar + usar o lançador destaca criaturas hostis próximas com Glowing temporário, sem partículas.
- Escalada inicial: agachar com o lançador equipado e encostar em uma parede para aderir; olhar para cima/baixo sobe/desce.
- Texturas, sons e catálogo Spider-Man preservados nos recursos.

## Controles
- Botão direito: disparar a teia e manter a corda presa ao bloco mirado.
- Mover a câmera: direcionar o balanço.
- Soltar botão direito: soltar a teia.
- Agachar + botão direito: sentido-aranha.
- Agachar encostado a uma parede com o lançador equipado: aderir.
- Olhar para cima/baixo durante a aderência: subir/descer.

## Ainda pendente
- Corda com espessura/textura de fio trançado (atualmente é geometria de linha).
- Ajuste fino da física em jogo e múltiplas teias.
- Web Zip, pulo duplo e salto na parede.
- Renderer de jogador para aplicar os 14 trajes e selecionar/trocar trajes.
- Modelos e animações originais via GeckoLib.
- Demais habilidades, itens, receitas e progressão da árvore original.
- Efeitos especiais e itens como Web Bomb, Web Shield e Web Fists.

Os arquivos de referência KubeJS/Palladium não são executados diretamente pelo Fabric; as mecânicas precisam ser reimplementadas em Java.

## Build
Java 17 e Gradle 8.7: `gradle build`. O JAR fica em `build/libs/`.
