SUMMARY = "libConfuse is a configuration file parser library"
LICENSE = "ISC"
LIC_FILES_CHKSUM = "file://LICENSE;md5=42fa47330d4051cd219f7d99d023de3a"

SRC_URI = "https://github.com/libconfuse/libconfuse/releases/download/v${PV}/confuse-${PV}.tar.gz"
SRC_URI[sha256sum] = "180f7f09deaee63a24668f99410b0258e5b2eba2398aa1e6c552bdfb5e59ddb5"

UPSTREAM_CHECK_URI = "https://github.com/libconfuse/libconfuse/releases"
UPSTREAM_CHECK_REGEX = "releases/tag/v(?P<pver>\d+(\.\d+)+)"

inherit autotools-brokensep pkgconfig gettext

S = "${UNPACKDIR}/confuse-${PV}"

BBCLASSEXTEND = "native nativesdk"
