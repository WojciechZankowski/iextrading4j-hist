# Change Log
All notable changes to this project will be documented in this file.

## Unreleased

### Changed

* Refreshed Java 8-compatible build dependencies and CI, with aggregate coverage.
* Added Java 25 to the compatibility matrix.
* Migrated the release profile to the Central Publisher Portal.
* Updated PCAP samples to accept a capture path and close handles on failure.

## [1.3.1] - 2019-05-11

### Changed

* Added getter for raw value of Sale Condition Flag in IEXTradeMessage

## [1.3.0] - 2018-10-05

### Changed

* Changed message protocol from short value to enum: TOPS_1_5, TOPS_1_6, DEEP
* Removed message length to align with protocol specifications

## [1.2.0] - 2018-06-29

### Changed

* Fixed parsing flags in messages [#7](https://github.com/WojciechZankowski/iextrading4j-hist/issues/7)

[1.2.0]: https://github.com/WojciechZankowski/iextrading4j-hist/compare/IT4J_HIST_RELEASE_1_1_0...IT4J_HIST_RELEASE_1_2_0
[1.3.0]: https://github.com/WojciechZankowski/iextrading4j-hist/compare/IT4J_HIST_RELEASE_1_2_0...IT4J_HIST_RELEASE_1_3_0
[1.3.1]: https://github.com/WojciechZankowski/iextrading4j-hist/compare/IT4J_HIST_RELEASE_1_3_0...IT4J_HIST_RELEASE_1_3_1