#!/bin/bash
#
#	Useful bin scripts
#
#	Copyright 2026-2027 Mark Stephen Sobkow
#
#	Licensed under the Apache License, Version 2.0 (the "License");
#	you may not use this file except in compliance with the License.
#	You may obtain a copy of the License at
#
#		http://www.apache.org/licenses/LICENSE-2.0
#
#	Unless required by applicable law or agreed to in writing, software
#	distributed under the License is distributed on an "AS IS" BASIS,
#	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
#	See the License for the specific language governing permissions and
#	limitations under the License.
#
if [ "$YCF_HOME" == "" ]; then
	if [ ! -d /opt/mcf ]; then
		sudo mkdir /opt/mcf
		sudo chown $USER:$USER /opt/mcf
	fi;
	if [ ! -d /opt/mcf/v3_1 ]; then
		mkdir /opt/mcf/v3_1
	fi
	if [ ! -d /opt/mcf/v3_1/java ]; then
		mkdir /opt/mcf/v3_1/java
	fi
	export YCF_HOME=/opt/mcf/v3_1/java
fi
if [ "$YCF_HOME" != "" ]; then
	pushd $YCF_HOME
	for arepo in \
		bin-v3_1 \
		server.markhome.ycf \
		server.markhome.ycf.v3_1 \
		server.markhome.ycf.v3_1.secure \
		server.markhome.ycf.v3_1.intnet \
		server.markhome.ycf.v3_1.busmodel
	do
		if [ ! -d $arepo ]; then
			git clone git@github.com:msobkow/${arepo}.git
		fi
	done
	popd
fi
