// Description: Java 25 GiKb Table Permissions Interface.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.gikb.gikb;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;


public interface IGiKbTablePerms
{
	/**
	 *	Is the session allowed to create Cluster instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateCluster( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read Cluster instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadCluster( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update Cluster instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateCluster( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete Cluster instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteCluster( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create DefClass instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateDefClass( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read DefClass instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadDefClass( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update DefClass instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateDefClass( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete DefClass instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteDefClass( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelBoilerplate instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelBoilerplate( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelBoilerplate instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelBoilerplate( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelBoilerplate instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelBoilerplate( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelBoilerplate instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelBoilerplate( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelBuiltin instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelBuiltin( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelBuiltin instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelBuiltin( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelBuiltin instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelBuiltin( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelBuiltin instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelBuiltin( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelCache instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelCache( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelCache instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelCache( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelCache instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelCache( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelCache instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelCache( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelCall instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelCall( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelCall instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelCall( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelCall instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelCall( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelCall instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelCall( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelConstrain instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelConstrain( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelConstrain instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelConstrain( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelConstrain instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelConstrain( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelConstrain instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelConstrain( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelCounter instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelCounter( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelCounter instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelCounter( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelCounter instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelCounter( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelCounter instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelCounter( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelError instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelError( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelError instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelError( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelError instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelError( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelError instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelError( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelExecutable instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelExecutable( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelExecutable instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelExecutable( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelExecutable instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelExecutable( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelExecutable instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelExecutable( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelExpansion instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelExpansion( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelExpansion instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelExpansion( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelExpansion instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelExpansion( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelExpansion instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelExpansion( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelInstruction instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelInstruction( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelInstruction instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelInstruction( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelInstruction instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelInstruction( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelInstruction instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelInstruction( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelIterator instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelIterator( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelIterator instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelIterator( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelIterator instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelIterator( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelIterator instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelIterator( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelModifier instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelModifier( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelModifier instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelModifier( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelModifier instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelModifier( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelModifier instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelModifier( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelPop instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelPop( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelPop instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelPop( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelPop instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelPop( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelPop instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelPop( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelPrefixLine instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelPrefixLine( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelPrefixLine instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelPrefixLine( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelPrefixLine instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelPrefixLine( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelPrefixLine instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelPrefixLine( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelReference instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelReference( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelReference instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelReference( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelReference instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelReference( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelReference instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelReference( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelSequence instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelSequence( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelSequence instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelSequence( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelSequence instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelSequence( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelSequence instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelSequence( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelSpread instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelSpread( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelSpread instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelSpread( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelSpread instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelSpread( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelSpread instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelSpread( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelSwitch instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelSwitch( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelSwitch instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelSwitch( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelSwitch instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelSwitch( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelSwitch instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelSwitch( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GelSwitchLimb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGelSwitchLimb( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GelSwitchLimb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGelSwitchLimb( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GelSwitchLimb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGelSwitchLimb( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GelSwitchLimb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGelSwitchLimb( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GenBind instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGenBind( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GenBind instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGenBind( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GenBind instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGenBind( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GenBind instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGenBind( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GenFile instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGenFile( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GenFile instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGenFile( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GenFile instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGenFile( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GenFile instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGenFile( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GenItem instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGenItem( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GenItem instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGenItem( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GenItem instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGenItem( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GenItem instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGenItem( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GenIterator instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGenIterator( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GenIterator instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGenIterator( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GenIterator instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGenIterator( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GenIterator instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGenIterator( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GenReference instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGenReference( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GenReference instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGenReference( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GenReference instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGenReference( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GenReference instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGenReference( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GenRule instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGenRule( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GenRule instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGenRule( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GenRule instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGenRule( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GenRule instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGenRule( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create GenTrunc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateGenTrunc( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read GenTrunc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadGenTrunc( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update GenTrunc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateGenTrunc( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete GenTrunc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteGenTrunc( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create HostNode instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateHostNode( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read HostNode instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadHostNode( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update HostNode instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateHostNode( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete HostNode instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteHostNode( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create RuleCart instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateRuleCart( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read RuleCart instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadRuleCart( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update RuleCart instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateRuleCart( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete RuleCart instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteRuleCart( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create RuleType instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateRuleType( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read RuleType instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadRuleType( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update RuleType instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateRuleType( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete RuleType instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteRuleType( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SecApp instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSecApp( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SecApp instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSecApp( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SecApp instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSecApp( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SecApp instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSecApp( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SecDevice instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSecDevice( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SecDevice instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSecDevice( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SecDevice instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSecDevice( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SecDevice instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSecDevice( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SecForm instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSecForm( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SecForm instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSecForm( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SecForm instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSecForm( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SecForm instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSecForm( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SecGroup instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSecGroup( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SecGroup instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSecGroup( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SecGroup instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSecGroup( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SecGroup instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSecGroup( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SecGroupForm instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSecGroupForm( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SecGroupForm instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSecGroupForm( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SecGroupForm instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSecGroupForm( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SecGroupForm instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSecGroupForm( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SecGrpInc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSecGrpInc( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SecGrpInc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSecGrpInc( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SecGrpInc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSecGrpInc( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SecGrpInc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSecGrpInc( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SecGrpMemb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSecGrpMemb( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SecGrpMemb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSecGrpMemb( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SecGrpMemb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSecGrpMemb( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SecGrpMemb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSecGrpMemb( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SecSession instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSecSession( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SecSession instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSecSession( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SecSession instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSecSession( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SecSession instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSecSession( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SecUser instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSecUser( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SecUser instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSecUser( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SecUser instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSecUser( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SecUser instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSecUser( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create SysCluster instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateSysCluster( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read SysCluster instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadSysCluster( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update SysCluster instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateSysCluster( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete SysCluster instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteSysCluster( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create TSecGroup instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateTSecGroup( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read TSecGroup instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadTSecGroup( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update TSecGroup instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateTSecGroup( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete TSecGroup instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteTSecGroup( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create TSecGrpInc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateTSecGrpInc( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read TSecGrpInc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadTSecGrpInc( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update TSecGrpInc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateTSecGrpInc( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete TSecGrpInc instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteTSecGrpInc( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create TSecGrpMemb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateTSecGrpMemb( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read TSecGrpMemb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadTSecGrpMemb( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update TSecGrpMemb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateTSecGrpMemb( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete TSecGrpMemb instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteTSecGrpMemb( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create Tenant instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateTenant( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read Tenant instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadTenant( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update Tenant instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateTenant( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete Tenant instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteTenant( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create Tool instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateTool( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read Tool instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadTool( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update Tool instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateTool( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete Tool instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteTool( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to create ToolSet instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowCreateToolSet( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to read ToolSet instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowReadToolSet( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to update ToolSet instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowUpdateToolSet( GiKbAuthorization Authorization );

	/**
	 *	Is the session allowed to delete ToolSet instances?
	 *
	 *	@param	Authorization	The session authorization information.
	 */
	boolean allowDeleteToolSet( GiKbAuthorization Authorization );
}
