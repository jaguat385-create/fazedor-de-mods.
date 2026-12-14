# Mapa de conversão — Projecto Borne

Fonte analisada: Powerborne Heroes 1.20.1-0.6.1.

## Inventário
- 14 variantes de traje: default, advanced2, amazing2, bagman, bnd, cyborg, midnight, negative_zone, noir, scarlet, stark_suit, unlimited, webbed e webman.
- 125 arquivos de recursos Spider-Man/web copiados no pacote completo.
- 90 entradas de habilidade no arquivo Palladium spiderman.json.
- 81 arquivos KubeJS/Palladium/dados mantidos como referência no pacote completo.

## Estado
- Lançador de teia: implementado como puxão até o bloco apontado.
- Partículas: implementadas com partículas vanilla.
- Sentido-aranha: implementado como alerta visual de monstros próximos, sem dano.
- Sons e texturas: incluídos no ZIP completo, não neste diretório GitHub de validação.
- Trajes: texturas incluídas; renderer de jogador ainda pendente.
- Balanço com corda, web zip, escalada em paredes/tetos, pulo duplo, animações, renderer Geo/GeckoLib, seleção de trajes, progressão e receitas: pendentes.

Os arquivos de referência não são executados pelo Fabric. Cada sistema pendente precisa ser refeito em Java e integrado ao renderer/controles.
