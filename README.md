# IEXTrading4j HIST: Open source IEX Trading TOPS, DEEP, and DEEP+ library

[![Build Status](https://github.com/WojciechZankowski/iextrading4j-hist/actions/workflows/main.yml/badge.svg?branch=master)](https://github.com/WojciechZankowski/iextrading4j-hist/actions/workflows/main.yml?query=branch%3Amaster)
[![Maven Central](https://img.shields.io/maven-central/v/pl.zankowski/iextrading4j-hist-all?logo=apachemaven&color=blue)](https://central.sonatype.com/artifact/pl.zankowski/iextrading4j-hist-all)
[![codecov](https://codecov.io/gh/WojciechZankowski/iextrading4j-hist/branch/master/graph/badge.svg)](https://codecov.io/gh/WojciechZankowski/iextrading4j-hist)
[![Quality Gate](https://sonarcloud.io/api/project_badges/measure?project=pl.zankowski%3Aiextrading4j-hist&metric=alert_status)](https://sonarcloud.io/project/overview?id=pl.zankowski%3Aiextrading4j-hist)

## Table of Contents

* [Quick Start](#quick-start)
* [Description](#description)
* [Modules and building](#modules-and-building)
* [IEX Trading](#iex-trading)
  * [DEEP](#deep)
  * [TOPS](#tops)
* [Sample](#sample)
* [Roadmap](#roadmap)
* [License](#license)

## Quick Start

Java SE 8 or greater is required to use IEXTrading4j HIST library.

```xml
<dependency>
	<groupId>pl.zankowski</groupId>
	<artifactId>iextrading4j-hist-all</artifactId>
	<version>2.0.0-SNAPSHOT</version>
</dependency>
```

The existing parsers target these specifications:

* TOPS 1.6 version 1.66 - October 19, 2021
* TOPS 1.5 version 1.56 - May 9, 2017
* DEEP version 1.08 - October 19, 2021
* DEEP+ version 1.06 - October 8, 2026

## Description

This library decodes IEX market data messages from binary UDP payloads into
Java objects. It does not retrieve market data or manage live connections.
For current specifications, sample captures, and access requirements, see
[IEX market data resources](https://www.iex.io/resources/trading/market-data).

Equity snapshot formats and options SBE foundations are supported. Live TCP
connections and snapshot synchronization remain application responsibilities;
see the [modernization plan](MODERNIZATION_PLAN.md).

## Modules and building

| Module | Purpose |
| --- | --- |
| `iextrading4j-hist-api` | Shared transport, framing, values, and binary utilities |
| `iextrading4j-hist-equities` | TOPS, DEEP, and DEEP+ equity decoders |
| `iextrading4j-hist-options` | Options transport/SBE foundation and TOPS/DEEP template support |
| `iextrading4j-hist-all` | Dependency aggregator for the library modules |
| `iextrading4j-hist-samples` | PCAP reader examples |
| `iextrading4j-hist-test` | Integration fixtures and aggregate coverage |
| `iextrading4j-hist-performance` | JMH benchmarks |

Build and run the tests with Maven 3.6.3+ and JDK 8, 11, 17, 21, or 25:

```shell
mvn clean verify
```

Format Java sources with Palantir Java Format through Spotless:

```shell
mvn spotless:apply
mvn spotless:check
```

Spotless 3.12.0 requires Maven to run on JDK 17 or newer.

The aggregate JaCoCo report is written to
`iextrading4j-hist-test/target/site/jacoco-aggregate/index.html`. See
[CONTRIBUTING.md](.github/CONTRIBUTING.md) for release and CI details.

## IEX Trading

IEX A Fair, Simple, Transparent Exchange.

IEX is a stock exchange based in the United States. Started by Brad Katsuyama, it opened for trading on October 25, 2013. The company’s offices are located at 4 World Trade Center in New York City. The matching engine is located across the Hudson River in Weehawken, New Jersey, and the initial point of presence is located in a data center in Secaucus, New Jersey. IEX's main innovation is a 38-mile coil of optical fiber placed in front of its trading engine. This 350 microsecond delay adds a round-trip delay of 0.0007 seconds and is designed to negate the certain speed advantages utilized by some high-frequency traders.

IEX was created in response to questionable trading practices that had become widely used across traditional public Wall Street exchanges as well as dark pools and other alternative trading systems. The IEX exchange aims to attract investors by promising to "play fair" by operating in a transparent and straightforward manner, while also helping to level the playing field for traders. Strategies to achieve those goals include:

* Publishing the matching rules used in the exchanges's computerized order matching engine.
* Offering a limited number of simple and familiar order types.
* Charging fixed fees on most orders (or a flat percentage rate on small orders).
* Ensuring market pricing data arrives at external points of presence simultaneously.
* Slightly delaying market pricing data to all customers (no colocation).
* Refusing to pay for order flow.

See also [IEX Exchange](https://www.iex.io/equities).

### DEEP

DEEP is used to receive real-time depth of book quotations direct from IEX. The depth of book quotations received via DEEP provide an aggregated size of resting displayed orders at a price and side, and do not indicate the size or number of individual orders at any price level. Non-displayed orders and non-displayed portions of reserve orders are not represented in DEEP.

DEEP also provides last trade price and size information. Trades resulting from either displayed or non-displayed orders matching on IEX will be reported. Routed executions will not be reported.

### TOPS

TOPS is used to receive real-time top of book quotations direct from IEX. The quotations received via TOPS provide an aggregated size and do not indicate the size or number of individual orders at the best bid or ask. Non-displayed orders and non-displayed portions of reserve orders are not represented in TOPS.

TOPS also provides last trade price and size information. Trades resulting from either displayed or non-displayed orders matching on IEX will be reported. Routed executions will not be reported.

## Sample

Once you have extracted an IEX UDP payload as a `byte[]`, decode it with the
appropriate parser:

```java
import pl.zankowski.iextrading4j.hist.api.message.DeepMessage;
import pl.zankowski.iextrading4j.hist.api.message.DeepPlusMessage;
import pl.zankowski.iextrading4j.hist.api.message.TopsMessage;
import pl.zankowski.iextrading4j.hist.equities.tops.TopsMessageBlock;
import pl.zankowski.iextrading4j.hist.equities.deep.DeepMessageBlock;
import pl.zankowski.iextrading4j.hist.equities.deep.plus.DeepPlusMessageBlock;

TopsMessageBlock tops = TopsMessageBlock.createIEXSegment(topsPayload);
DeepMessageBlock deep = DeepMessageBlock.createIEXSegment(deepPayload);
DeepPlusMessageBlock deepPlus = DeepPlusMessageBlock.createIEXSegment(deepPlusPayload);

for (TopsMessage message : tops.getMessages()) { /* handle TOPS messages */ }
for (DeepMessage message : deep.getMessages()) { /* handle DEEP messages */ }
for (DeepPlusMessage message : deepPlus.getMessages()) { /* handle DEEP+ messages */ }
```

The feed interfaces identify supported message classes, including shared types:

| Messages | TOPS | DEEP | DEEP+ |
| --- | --- | --- | --- |
| System event, security directory, trading status, operational halt, short sale price test, retail liquidity, trade | Yes | Yes | Yes |
| Official price, auction information | Yes | Yes | No |
| Security event | No | Yes | Yes |
| Quote update | Yes | No | No |
| Price level update | No | Yes | No |
| Add, modify, delete and execute order; clear book | No | No | Yes |

`Message` is now an interface; custom subclasses of the former abstract class
can extend `AbstractMessage` instead. `Segment` is generic, and its
`getMessages()` returns the feed-specific message type. Code assigning the
result to `List<Message>` should use `List<? extends Message>` or the
appropriate feed type. This is a source and binary incompatible API change.
Previously serialized message objects are not compatible with the new hierarchy.

`TopsSample`, `DeepSample`, and `DeepPlusSample` in the samples module accept a PCAP file path
as their single argument when run from an IDE. They require libpcap or Npcap with WinPcap
compatibility enabled on Windows. The examples assume Ethernet/IP/UDP
packets containing the corresponding IEX feed; filter unrelated traffic
before using them.

The DEEP+ sample also processes legacy single-channel `DPLS` and channelized
`DPLC` captures using the same message decoder. Each sample accepts uncompressed
PCAP files and gzip-compressed `.pcap.gz` or `.cap.gz` files.

For example:

```shell
java -cp <sample-classpath> pl.zankowski.iextrading4j.hist.samples.DeepPlusSample <pcap>
```

## Roadmap

See [MODERNIZATION_PLAN.md](MODERNIZATION_PLAN.md).

## License

Code and documentation released under the Apache License, Version 2.0

Market data is subject to [IEX's access and usage terms](https://www.iex.io/resources/trading/market-data).

## Donations

To support this repository: bc1qv6cz6t302qvamxlhyr3m7mdwrnc7anqc35wp3t
