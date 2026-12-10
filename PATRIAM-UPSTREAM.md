## December 9, 2026

Upstream master through b29581718 declares Paper and Spigot 26.4 support. BlueMapAPI
96db23b5 updates only its Gradle wrapper. Keep the Paper implementation's shared flow-math
library, permission-filtered help and terrain-anchored cursor. The scanner and its
operator key remain deferred pending a preserving config migration. The 26.3 and 26.4
builds select their own resolved API and descriptor, so use the matching jar on each host.
Run the core/help and webapp test gates after the Vue, Vue I18n and Hammer.js updates.

## December 5, 2026

Integrated eleven commits through official `21f2b36eb4a9c113c03dee6f88857e96d3316ae4`.
Adopt HTTP request parsing hardening, read-only SQL key lookup, Chromium pointer lock,
Minecraft 26.4 status/biome compatibility and BlueCommands 2.0. The API gitlink advances to
`b6eda3e494af835ca1b17afa888f2db0fd5b05c9`; both API commits change build tooling only.

Preserve terrain-anchored zoom, popup layout, transactional map writes and the frontend
regression gate. Keep the fork's permission-filtered help with separate staff pages and
console access. BlueCommands now supplies its permission checker directly; command execution
and completion must retain actual grant filtering. The help import conflict retains the
fork's unloaded help and explicit component formatting. Status stays an explicit command.
No operator key or default is added, and the periodic scanner remains disabled with its
configuration key withheld. Deployment must preserve the separately managed live webroot.

## November 29, 2026

Integrated nine commits through official `baed11c4b837ab98875a24a2137cd48cc13f1822`.
The changes update the frontend packages (Three.js, Vue, Vue I18n and Sass), Node, Gradle
and build plugins. The BlueMapAPI submodule moves to `bed30758ea3ccb7781dce9eb4f08a87bc12067f3`;
its two incoming commits change only Gradle and Spotless. The app already uses Vue I18n's
Composition API and does not use the removed legacy pluralization methods.

Keep terrain-anchored cursor zoom, popup layout, transactional storage and the
permission-filtered help. The local frontend gate still runs before bundling and the Paper
jar still shares the flow-math library with its consumers. No server configuration keys
changed. The periodic scanner and its key remain withheld. The existing webroot is managed
separately from jar delivery. The upstream 5.29 instructions describe how to refresh it at
activation.

November 19 integration through official `7d80c0f0` adds immediate filling of the eight
concurrent tile-loading slots. Existing cursor zoom, popup layout, storage, help and the
periodic-scanner configuration hold remain unchanged. Earlier integration details follow.

# Patriam upstream integration

Master includes official BlueMap upstream/master through a61e143f (October 14, 2026),
including v5.29 and transactional storage, file-stream, tile caching and watcher repairs.
Patriam cursor zoom, popup layout, frontend regression gate and Paper 26.3 packaging remain.
The new upstream periodic fingerprint scanner is disabled in this release and its new
region-file-check-interval operator key is withheld: existing HOCON configuration has no
versioned migration contract. Filesystem-event watching and existing full-update interval remain.
No operator configuration is changed and no new metrics authority is introduced.
Help uses eight entries, actual command permissions, ordinary/staff sections and console
readability. The old no-argument status is available explicitly as /bluemap status.
