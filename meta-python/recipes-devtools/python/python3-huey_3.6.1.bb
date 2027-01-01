SUMMARY = "a little task queue for python"
SECTION = "devel/python"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=5cac039fcc82f01141cc170b48f315d4"


SRC_URI[sha256sum] = "aeb7715ad2dbf3cf68c98178b01b6bee5804331d4edfa226c9dce87084d2eb4f"

RDEPENDS:${PN} += " \
	python3-datetime \
	python3-logging \
	python3-multiprocessing \
	python3-json \
"

inherit pypi python_setuptools_build_meta

DEPENDS += "python3-wheel-native"

