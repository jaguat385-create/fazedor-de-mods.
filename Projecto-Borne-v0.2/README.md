# Projecto Borne v0.3.0

Minecraft Java 1.20.1 · Fabric · Java 17

## Sistemas implementados
- Lançador de teia com ancoragem em blocos.
- Corda renderizada como linha contínua no mundo. Não usa partículas para representar a teia.
- Física inicial de balanço com corda de comprimento fixo e impulso tangencial.
- Soltar o botão libera a corda e toca o som de soltura.
- Web Zip: impulso rápido em direção ao bloco mirado.
- Sentido-aranha: agachar + usar o lançador destaca criaturas hostis próximas com Glowing temporário, sem partículas.
- Escalada inicial: agachar com o lançador equipado e encostar em uma parede para aderir; olhar para cima/baixo sobe/desce.
- Texturas, sons e catálogo Spider-Man preservados nos recursos.

## Controles
- Botão direito com lançador: prender a teia no bloco mirado.
- Mover a câmera: direcionar o balanço.
- Soltar botão direito: liberar a corda.
- Agachar + botão direito com lançador: sentido-aranha.
- Agachar encostado a uma parede com lançador equipado: aderir.
- Olhar para cima/baixo durante a aderência: subir/descer.
- Botão direito com Web Zip: avançar rapidamente até o bloco mirado.

## Ainda pendente
- Corda com espessura/textura trançada (atualmente linha geométrica).
- Ajuste fino da física e múltiplas teias.
- Pulo duplo e salto na parede.
- Renderer de jogador para aplicar os 14 trajes e sistema de seleção/troca.
- Modelos e animações originais via GeckoLib.
- Web Bomb, Web Shield, Web Fists, Web Blossom e demais habilidades/receitas/progressão.

Os arquivos de referência KubeJS/Palladium não são executados diretamente pelo Fabric; as mecânicas precisam ser reimplementadas em Java.
