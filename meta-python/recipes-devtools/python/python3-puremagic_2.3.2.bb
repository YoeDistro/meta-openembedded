SUMMARY = "Pure python implementation of magic file detection"
DESCRIPTION = "puremagic identifies a file by its magic numbers, like \
libmagic, but in pure Python without external dependencies."
HOMEPAGE = "https://github.com/cdgriffith/puremagic"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=ac85ec1f210835a5806bc00df0be30d7"

SRC_URI[sha256sum] = "8e3791bbb781ea25805bbb2e5e477b1935285cdcd9845d2da6a7454c651d3980"

inherit pypi python_setuptools_build_meta

DEPENDS += "python3-setuptools-scm-native"

RDEPENDS:${PN} += " \
    python3-compression \
    python3-core \
    python3-json \
    python3-netclient \
"

BBCLASSEXTEND = "native nativesdk"
