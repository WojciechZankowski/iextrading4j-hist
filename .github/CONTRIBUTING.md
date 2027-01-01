# How to contribute

I like to encourage you to contribute to the repository.
This should be as easy as possible for you but there are a few things to consider when contributing.
The following guidelines for contribution should be followed if you want to submit a pull request.

## How to prepare

* You need a [GitHub account](https://github.com/signup/free)
* Submit an [issue ticket](https://github.com/WojciechZankowski/iextrading4j-hist/issues) for your issue if there is no one yet.
	* Describe the issue and include steps to reproduce if it's a bug.
	* Ensure to mention the earliest version that you know is affected.
* If you are able and want to fix this, fork the repository on GitHub

## Make Changes

* In your forked repository, create a topic branch for your upcoming patch. (e.g. `feature--autoplay` or `bugfix--ios-crash`)
	* Usually this is based on the master branch.
	* Create a branch based on master; `git branch
	fix/master/my_contribution master` then checkout the new branch with `git
	checkout fix/master/my_contribution`.  Please avoid working directly on the `master` branch.
* Make sure you stick to the coding style that is used already.
* Make use of the `.editorconfig`-file if provided with the repository.
* Make commits of logical units and describe them properly.
* Check for unnecessary whitespace with `git diff --check` before committing.

* If possible, submit tests to your patch / new feature so it can be tested easily.
* Assure nothing is broken by running all the tests.

## Build and compatibility

Use Maven 3.6.3 or newer and JDK 8, 11, 17, 21, or 25:

```shell
mvn clean verify
```

The compiler targets the Java 8 language and API. CI also runs on Java 8, 11,
17, 21, and 25.

Coverage is aggregated in
`../iextrading4j-hist-test/target/site/jacoco-aggregate`. Codecov uploads use the
`CODECOV_TOKEN` repository secret; fork and Dependabot pull requests may
require Codecov's tokenless-upload configuration or a Dependabot secret.
SonarCloud analysis runs on JDK 25 when `SONAR_TOKEN` is available. Dependabot
proposes Maven and GitHub Actions updates weekly; check Java 8 compatibility
before accepting them.

## Publishing

The `release` profile uses the Central Publisher Portal instead of the retired
OSSRH service. Publishing requires Maven 3.9+, access to the `pl.zankowski`
namespace in the Portal, a Central user token in Maven `settings.xml` under
server ID `central`, and a configured GPG signing key. See the
[Central publishing guide](https://central.sonatype.org/publish/publish-portal-maven/)
and [signing requirements](https://central.sonatype.org/publish/requirements/).

Before a release, update the reactor version: the current `2.0.0-SNAPSHOT` artifacts
have already been published. To inspect an unsigned bundle locally without
uploading it, run:

```shell
mvn -Prelease -Dgpg.skip=true -DskipUpload=true deploy
```

The bundle is written under `target/central-publishing/`; it is not suitable
for publishing without signatures. For an actual release, run
`mvn -Prelease deploy` with signing and credentials configured, then review and
publish the validated deployment in the Central Portal. Snapshot publishing
requires enabling snapshots for the namespace in the Portal.

## Submit Changes

* Push your changes to a topic branch in your fork of the repository.
* Open a pull request to the original repository and choose the right original branch you want to patch.
	_Advanced users may install the `hub` gem and use the [`hub pull-request` command](https://hub.github.com/hub.1.html)._
* If not done in commit messages (which you really should do) please reference and update your issue with the code changes. But _please do not close the issue yourself_.
_Notice: You can [turn your previously filed issues into a pull-request here](http://issue2pr.herokuapp.com/)._
* Even if you have write access to the repository, do not directly push or merge pull-requests. Let another team member review your pull request and approve.

# Additional Resources

* [General GitHub documentation](http://help.github.com/)
* [GitHub pull request documentation](https://help.github.com/articles/about-pull-requests/)
* [Read the Issue Guidelines by @necolas](https://github.com/necolas/issue-guidelines/blob/master/CONTRIBUTING.md) for more details
