/*
 *	server.markhome.giai.v1_1.ycf.v2_13.cfcore - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 2.13 Code Fractal Core
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 2.13 Code Fractal Core source code components are Licensed under the GiAI Ethical General Public License, Version 1.1 or later,
 *	or under a GiAI Ethical Commercial License, Version 1.1 or later (see samples for details about what capabilties each Commercial License grants.) To purchase GiAI 1.1 Ethical Commercial
 *	Licenses, contact Mark Stephen Sobkow at mail:mark.sobkow@gmail.com and negotiate terms to cover your legal requirements for your product and tool development plans, arrange payment
 *	using Canadian legal currency transfer facilities, and receive your customized Commercial License granting permission to extend, enhance, and possibly modify the licensed code.  The
 *	specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Yorkton Code Fractal 2.13 Code Fractal Core is an "ethical" projects because all of the source code requires that users, developers, integrators, or distributors of any kind that
 *	rely on this code base are required to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court of Canada, usually through Canadian
 *	Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court interpretations, it provides solid guarantees
 *	of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make political and religious choices as you see fit, and to
 *	expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody who is in Canada that is a Human Being regardless of race,
 *	creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the GiAI Ethical licenses DO NOT recognize the use of the "Notwithstanding
 *	Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights. Human Rights are endemic to being a human being and may NOT be overridden nor
 *	taken away at the stroke of a pen by any level of government in Canada or elsewhere.
 *
 *	No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI are licensed under Ethical GPL and Ethical LGPL terms, only civilized nations that respect human rights as described by the Canadian
 *	Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the GiAI technology. If your nation is guilty of war crimes, genocide, invading other
 *	nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the pursuit of a
 *	happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic Human
 *	Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation, state, province, or territory violates human rights as described above. An
 *	Ethical Development License grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the
 *	business environment of the client, but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only
 *	direct employees of the organization may even use the resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted
 *	the right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any
 *	organizational or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally
 *	granted the right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application
 *	and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally
 *	granted the rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of
 *	service provisioning, divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization,
 *	the terms of the license have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the License or
 *	Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URL.  You should also have received samples of the various GiAI licenses with this module of application code or
 *	driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at the following URL if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	You may obtain copies of the Apache License URL if copies have not been included with this source code module:
 *
 *	    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mail:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v2_13.cfcore;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.cfgenkb.*;

public interface ICFGenKbTablePerms
{
	/**
	 *	Is the session allowed to create Cluster instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateCluster( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read Cluster instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadCluster( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update Cluster instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateCluster( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete Cluster instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteCluster( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create DefClass instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateDefClass( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read DefClass instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadDefClass( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update DefClass instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateDefClass( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete DefClass instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteDefClass( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelBoilerplate instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelBoilerplate( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelBoilerplate instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelBoilerplate( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelBoilerplate instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelBoilerplate( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelBoilerplate instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelBoilerplate( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelBuiltin instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelBuiltin( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelBuiltin instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelBuiltin( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelBuiltin instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelBuiltin( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelBuiltin instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelBuiltin( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelCache instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelCache( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelCache instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelCache( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelCache instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelCache( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelCache instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelCache( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelCall instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelCall( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelCall instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelCall( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelCall instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelCall( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelCall instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelCall( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelConstrain instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelConstrain( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelConstrain instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelConstrain( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelConstrain instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelConstrain( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelConstrain instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelConstrain( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelCounter instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelCounter( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelCounter instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelCounter( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelCounter instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelCounter( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelCounter instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelCounter( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelError instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelError( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelError instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelError( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelError instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelError( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelError instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelError( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelExecutable instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelExecutable( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelExecutable instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelExecutable( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelExecutable instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelExecutable( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelExecutable instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelExecutable( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelExpansion instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelExpansion( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelExpansion instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelExpansion( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelExpansion instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelExpansion( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelExpansion instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelExpansion( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelInstruction instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelInstruction( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelInstruction instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelInstruction( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelInstruction instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelInstruction( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelInstruction instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelInstruction( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelIterator instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelIterator( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelIterator instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelIterator( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelIterator instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelIterator( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelIterator instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelIterator( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelModifier instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelModifier( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelModifier instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelModifier( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelModifier instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelModifier( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelModifier instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelModifier( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelPop instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelPop( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelPop instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelPop( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelPop instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelPop( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelPop instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelPop( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelPrefixLine instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelPrefixLine( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelPrefixLine instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelPrefixLine( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelPrefixLine instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelPrefixLine( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelPrefixLine instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelPrefixLine( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelReference instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelReference( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelReference instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelReference( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelReference instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelReference( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelReference instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelReference( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelSequence instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelSequence( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelSequence instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelSequence( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelSequence instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelSequence( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelSequence instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelSequence( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelSpread instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelSpread( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelSpread instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelSpread( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelSpread instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelSpread( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelSpread instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelSpread( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelSwitch instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelSwitch( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelSwitch instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelSwitch( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelSwitch instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelSwitch( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelSwitch instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelSwitch( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelSwitchLimb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelSwitchLimb( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelSwitchLimb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelSwitchLimb( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelSwitchLimb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelSwitchLimb( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelSwitchLimb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelSwitchLimb( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GenBind instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGenBind( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GenBind instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGenBind( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GenBind instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGenBind( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GenBind instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGenBind( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GenFile instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGenFile( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GenFile instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGenFile( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GenFile instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGenFile( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GenFile instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGenFile( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GenItem instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGenItem( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GenItem instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGenItem( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GenItem instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGenItem( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GenItem instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGenItem( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GenIterator instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGenIterator( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GenIterator instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGenIterator( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GenIterator instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGenIterator( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GenIterator instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGenIterator( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GenReference instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGenReference( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GenReference instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGenReference( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GenReference instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGenReference( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GenReference instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGenReference( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GenRule instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGenRule( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GenRule instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGenRule( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GenRule instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGenRule( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GenRule instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGenRule( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GenTrunc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGenTrunc( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GenTrunc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGenTrunc( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GenTrunc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGenTrunc( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GenTrunc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGenTrunc( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create HostNode instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateHostNode( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read HostNode instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadHostNode( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update HostNode instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateHostNode( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete HostNode instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteHostNode( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create RuleCart instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateRuleCart( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read RuleCart instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadRuleCart( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update RuleCart instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateRuleCart( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete RuleCart instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteRuleCart( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create RuleType instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateRuleType( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read RuleType instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadRuleType( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update RuleType instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateRuleType( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete RuleType instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteRuleType( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SecApp instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSecApp( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SecApp instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSecApp( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SecApp instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSecApp( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SecApp instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSecApp( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SecDevice instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSecDevice( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SecDevice instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSecDevice( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SecDevice instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSecDevice( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SecDevice instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSecDevice( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SecForm instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSecForm( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SecForm instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSecForm( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SecForm instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSecForm( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SecForm instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSecForm( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SecGroup instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSecGroup( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SecGroup instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSecGroup( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SecGroup instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSecGroup( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SecGroup instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSecGroup( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SecGroupForm instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSecGroupForm( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SecGroupForm instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSecGroupForm( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SecGroupForm instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSecGroupForm( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SecGroupForm instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSecGroupForm( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SecGrpInc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSecGrpInc( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SecGrpInc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSecGrpInc( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SecGrpInc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSecGrpInc( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SecGrpInc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSecGrpInc( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SecGrpMemb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSecGrpMemb( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SecGrpMemb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSecGrpMemb( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SecGrpMemb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSecGrpMemb( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SecGrpMemb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSecGrpMemb( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SecSession instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSecSession( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SecSession instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSecSession( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SecSession instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSecSession( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SecSession instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSecSession( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SecUser instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSecUser( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SecUser instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSecUser( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SecUser instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSecUser( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SecUser instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSecUser( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SysCluster instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSysCluster( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SysCluster instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSysCluster( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SysCluster instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSysCluster( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SysCluster instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSysCluster( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create TSecGroup instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateTSecGroup( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read TSecGroup instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadTSecGroup( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update TSecGroup instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateTSecGroup( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete TSecGroup instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteTSecGroup( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create TSecGrpInc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateTSecGrpInc( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read TSecGrpInc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadTSecGrpInc( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update TSecGrpInc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateTSecGrpInc( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete TSecGrpInc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteTSecGrpInc( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create TSecGrpMemb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateTSecGrpMemb( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read TSecGrpMemb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadTSecGrpMemb( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update TSecGrpMemb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateTSecGrpMemb( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete TSecGrpMemb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteTSecGrpMemb( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create Tenant instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateTenant( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read Tenant instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadTenant( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update Tenant instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateTenant( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete Tenant instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteTenant( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create Tool instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateTool( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read Tool instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadTool( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update Tool instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateTool( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete Tool instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteTool( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create ToolSet instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateToolSet( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read ToolSet instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadToolSet( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update ToolSet instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateToolSet( CFGenKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete ToolSet instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteToolSet( CFGenKbAuthorization Authorization );
}
