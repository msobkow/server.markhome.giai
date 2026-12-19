/*
 *	server.markhome.giai.v1_1.ycf - Guided Intelligence Architecture Implementation Yorkton Code Fractal 1.1.42
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI Yorkton Code Fractal 1.1.42 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients.  This code base is a direct copy and refactor
 *	pass of the Alpha 20 202611290000 code that was released for Yorkton Code Fractal 2.13.42-alpha20-202611290000; only the names of the packages, directories,
 *	licensing, and virtually everything else has changed, but the essence of how the Fractal operates and provides its functionality is unchanged.  Once this version
 *	successfully runs the knowledge base and models for the GiAI 1.1 systems, Alpha 21 will be released based on this variant of the code, and the code under
 *	The github repository git://github.com/msobkow/server.markhome.giai.giaiycf will be decommissioned and no longer included in the line and source counts for
 *	the project.
 *
 *	The old 2.13 foundation library CFLib and its sub-packages becomes the foundation of the giai-v1_1-ycf-core Service interfaces and implementations; they are
 *	Licensed under the GNU Librery General Public License, Version 3.0 or later, or under a Commercial License purchased from Mark Stephen Sobkow by contacting
 *	him at mark.sobkow@gmai.com negotiating terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian
 *	legal currency transfer facilities, and receive your customized Commercial License granting permission to extend and enhance the GNU Library GPL 3.0 or
 *	later and GNU GPL 3.0 or later licensed code base.
 *
 *	Most other GiAI code is licensed under the GNU General Public License, Version 3.0 or later, or under a Commercial License purchesed from Mark Sobkow
 *	as described above, with the sole exception of the GiAISecure and GiAIInterNet Schema Definitions and their fractal and hand-written implementations,
 *	which are Licensed under the Apache 2.0 License, as they are used to form the foundations for code used to secure end development applications and systems
 *	according to national and local security considerations, and to access the InterNet according to any security restrictions required by the duly elected
 *	government of the nation in question and the implementation of the security considerations.
 *
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application
 *	source code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or
 *	if you violate International or Canadian Legal Restrictions on Software Development and Deployment.
 *
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian
 *	Application Source Code Development, Deployment, and Distribution.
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
 *	You may obtain a copy of the Open Source Licenses supported at:
 *
    http://gnu.org/
    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen
 *	Sobkow for a commercial license at mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: Apache-2.0-or-later
 *	SPDX-License-Identifier: LGPL-3.0-or-later
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.ycf.fcgenkbobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cflib.CFLib.xml.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKb.*;

public interface ICFGenKbGelCallTableObj
{
	ICFGenKbSchemaObj getSchema();
	void setSchema( ICFGenKbSchemaObj value );

	void minimizeMemory();

	String getTableName();
	String getTableDbName();

	Class getObjQualifyingClass();

	/**
	 *	Instantiate a new GelCall instance.
	 *
	 *	@return	A new instance.
	 */
	ICFGenKbGelCallObj newInstance();

	/**
	 *	Instantiate a new GelCall edition of the specified GelCall instance.
	 *
	 *	@return	A new edition.
	 */
	ICFGenKbGelCallEditObj newEditInstance( ICFGenKbGelCallObj orig );

	/**
	 *	Internal use only.
	 */
	ICFGenKbGelCallObj realiseGelCall( ICFGenKbGelCallObj Obj );

	/**
	 *	Internal use only.
	 */
	ICFGenKbGelCallObj createGelCall( ICFGenKbGelCallObj Obj );

	/**
	 *	Read a GelCall-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelCall-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ICFGenKbGelCallObj readGelCall( CFGenKbGelInstructionPKey pkey );

	/**
	 *	Read a GelCall-derived instance by it's primary key.
	 *
	 *	@param	pkey	The primary key identifying the instance to read.
	 *
	 *	@return	The GelCall-derived instance identified by the primary key,
	 *		or null if no such key value exists.
	 */
	ICFGenKbGelCallObj readGelCall( CFGenKbGelInstructionPKey pkey,
		boolean forceRead );

	ICFGenKbGelCallObj readCachedGelCall( CFGenKbGelInstructionPKey pkey );

	public void reallyDeepDisposeGelCall( ICFGenKbGelCallObj obj );

	void deepDisposeGelCall( CFGenKbGelInstructionPKey pkey );

	/**
	 *	Internal use only.
	 */
	ICFGenKbGelCallObj lockGelCall( CFGenKbGelInstructionPKey pkey );

	/**
	 *	Return a sorted list of all the GelCall-derived instances in the database.
	 *
	 *	@return	List of ICFGenKbGelCallObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ICFGenKbGelCallObj> readAllGelCall();

	/**
	 *	Return a sorted map of all the GelCall-derived instances in the database.
	 *
	 *	@return	List of ICFGenKbGelCallObj instance, sorted by their primary keys, which
	 *		may include an empty set.
	 */
	List<ICFGenKbGelCallObj> readAllGelCall( boolean forceRead );

	List<ICFGenKbGelCallObj> readCachedAllGelCall();

	/**
	 *	Get the CFGenKbGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	argTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	CFGenKbGelInstructionObj cached instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ICFGenKbGelCallObj readGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Get the CFGenKbGelInstructionObj instance for the primary key attributes.
	 *
	 *	@param	argTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	CFGenKbGelInstructionObj refreshed instance for the primary key, or
	 *		null if no such instance exists.
	 */
	ICFGenKbGelCallObj readGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId,
		boolean forceRead );

	/**
	 *	Get the map of CFGenKbGelInstructionObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	argTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of CFGenKbGelCallObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<ICFGenKbGelCallObj> readGelCallByTenantIdx( long TenantId );

	/**
	 *	Get the map of CFGenKbGelCallObj instances sorted by their primary keys for the duplicate TenantIdx key.
	 *
	 *	@param	argTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of CFGenKbGelCallObj cached instances sorted by their primary keys for the duplicate TenantIdx key,
	 *		which may be an empty set.
	 */
	List<ICFGenKbGelCallObj> readGelCallByTenantIdx( long TenantId,
		boolean forceRead );

	/**
	 *	Get the map of CFGenKbGelInstructionObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	argTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of CFGenKbGelCallObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<ICFGenKbGelCallObj> readGelCallByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of CFGenKbGelCallObj instances sorted by their primary keys for the duplicate GelCacheIdx key.
	 *
	 *	@param	argTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of CFGenKbGelCallObj cached instances sorted by their primary keys for the duplicate GelCacheIdx key,
	 *		which may be an empty set.
	 */
	List<ICFGenKbGelCallObj> readGelCallByGelCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of CFGenKbGelInstructionObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	argChainInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argChainInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argChainInstGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of CFGenKbGelCallObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<ICFGenKbGelCallObj> readGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Get the map of CFGenKbGelCallObj instances sorted by their primary keys for the duplicate ChainIdx key.
	 *
	 *	@param	argChainInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argChainInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argChainInstGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of CFGenKbGelCallObj cached instances sorted by their primary keys for the duplicate ChainIdx key,
	 *		which may be an empty set.
	 */
	List<ICFGenKbGelCallObj> readGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId,
		boolean forceRead );

	/**
	 *	Get the map of CFGenKbGelCallObj instances sorted by their primary keys for the duplicate CacheIdx key.
	 *
	 *	@param	argTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of CFGenKbGelCallObj cached instances sorted by their primary keys for the duplicate CacheIdx key,
	 *		which may be an empty set.
	 */
	List<ICFGenKbGelCallObj> readGelCallByCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Get the map of CFGenKbGelCallObj instances sorted by their primary keys for the duplicate CacheIdx key.
	 *
	 *	@param	argTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of CFGenKbGelCallObj cached instances sorted by their primary keys for the duplicate CacheIdx key,
	 *		which may be an empty set.
	 */
	List<ICFGenKbGelCallObj> readGelCallByCacheIdx( long TenantId,
		long GelCacheId,
		boolean forceRead );

	/**
	 *	Get the map of CFGenKbGelCallObj instances sorted by their primary keys for the duplicate SeqIdx key.
	 *
	 *	@param	argSeqInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argSeqInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argSeqInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of CFGenKbGelCallObj cached instances sorted by their primary keys for the duplicate SeqIdx key,
	 *		which may be an empty set.
	 */
	List<ICFGenKbGelCallObj> readGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId );

	/**
	 *	Get the map of CFGenKbGelCallObj instances sorted by their primary keys for the duplicate SeqIdx key.
	 *
	 *	@param	argSeqInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argSeqInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argSeqInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of CFGenKbGelCallObj cached instances sorted by their primary keys for the duplicate SeqIdx key,
	 *		which may be an empty set.
	 */
	List<ICFGenKbGelCallObj> readGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId,
		boolean forceRead );

	/**
	 *	Get the map of CFGenKbGelCallObj instances sorted by their primary keys for the duplicate CallInstIdx key.
	 *
	 *	@param	argCallInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argCallInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argCallInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of CFGenKbGelCallObj cached instances sorted by their primary keys for the duplicate CallInstIdx key,
	 *		which may be an empty set.
	 */
	List<ICFGenKbGelCallObj> readGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId );

	/**
	 *	Get the map of CFGenKbGelCallObj instances sorted by their primary keys for the duplicate CallInstIdx key.
	 *
	 *	@param	argCallInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argCallInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argCallInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of CFGenKbGelCallObj cached instances sorted by their primary keys for the duplicate CallInstIdx key,
	 *		which may be an empty set.
	 */
	List<ICFGenKbGelCallObj> readGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId,
		boolean forceRead );

	/**
	 *	Get the map of CFGenKbGelCallObj instances sorted by their primary keys for the duplicate PrevInstIdx key.
	 *
	 *	@param	argPrevInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argPrevInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argPrevInstGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of CFGenKbGelCallObj cached instances sorted by their primary keys for the duplicate PrevInstIdx key,
	 *		which may be an empty set.
	 */
	List<ICFGenKbGelCallObj> readGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId );

	/**
	 *	Get the map of CFGenKbGelCallObj instances sorted by their primary keys for the duplicate PrevInstIdx key.
	 *
	 *	@param	argPrevInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argPrevInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argPrevInstGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of CFGenKbGelCallObj cached instances sorted by their primary keys for the duplicate PrevInstIdx key,
	 *		which may be an empty set.
	 */
	List<ICFGenKbGelCallObj> readGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId,
		boolean forceRead );

	/**
	 *	Get the map of CFGenKbGelCallObj instances sorted by their primary keys for the duplicate NextInstIdx key.
	 *
	 *	@param	argNextInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argNextInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argNextInstGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of CFGenKbGelCallObj cached instances sorted by their primary keys for the duplicate NextInstIdx key,
	 *		which may be an empty set.
	 */
	List<ICFGenKbGelCallObj> readGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId );

	/**
	 *	Get the map of CFGenKbGelCallObj instances sorted by their primary keys for the duplicate NextInstIdx key.
	 *
	 *	@param	argNextInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argNextInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argNextInstGelInstId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@return	List of CFGenKbGelCallObj cached instances sorted by their primary keys for the duplicate NextInstIdx key,
	 *		which may be an empty set.
	 */
	List<ICFGenKbGelCallObj> readGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId,
		boolean forceRead );

	ICFGenKbGelCallObj readCachedGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	List<ICFGenKbGelCallObj> readCachedGelCallByTenantIdx( long TenantId );

	List<ICFGenKbGelCallObj> readCachedGelCallByGelCacheIdx( long TenantId,
		long GelCacheId );

	List<ICFGenKbGelCallObj> readCachedGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	List<ICFGenKbGelCallObj> readCachedGelCallByCacheIdx( long TenantId,
		long GelCacheId );

	List<ICFGenKbGelCallObj> readCachedGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId );

	List<ICFGenKbGelCallObj> readCachedGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId );

	List<ICFGenKbGelCallObj> readCachedGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId );

	List<ICFGenKbGelCallObj> readCachedGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId );

	void deepDisposeGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	void deepDisposeGelCallByTenantIdx( long TenantId );

	void deepDisposeGelCallByGelCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	void deepDisposeGelCallByCacheIdx( long TenantId,
		long GelCacheId );

	void deepDisposeGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId );

	void deepDisposeGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId );

	void deepDisposeGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId );

	void deepDisposeGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId );

	/**
	 *	Internal use only.
	 */
	ICFGenKbGelCallObj updateGelCall( ICFGenKbGelCallObj Obj );

	/**
	 *	Internal use only.
	 */
	void deleteGelCall( ICFGenKbGelCallObj Obj );

	/**
	 *	Internal use only.
	 *
	 *	@param	argTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argGelInstId	The GelCall key attribute of the instance generating the id.
	 */
	void deleteGelCallByPIdx( long TenantId,
		long GelCacheId,
		long GelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	argTenantId	The GelCall key attribute of the instance generating the id.
	 */
	void deleteGelCallByTenantIdx( long TenantId );

	/**
	 *	Internal use only.
	 *
	 *	@param	argTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argGelCacheId	The GelCall key attribute of the instance generating the id.
	 */
	void deleteGelCallByGelCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	argChainInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argChainInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argChainInstGelInstId	The GelCall key attribute of the instance generating the id.
	 */
	void deleteGelCallByChainIdx( Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	argTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argGelCacheId	The GelCall key attribute of the instance generating the id.
	 */
	void deleteGelCallByCacheIdx( long TenantId,
		long GelCacheId );

	/**
	 *	Internal use only.
	 *
	 *	@param	argSeqInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argSeqInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argSeqInstId	The GelCall key attribute of the instance generating the id.
	 */
	void deleteGelCallBySeqIdx( Long SeqInstTenantId,
		Long SeqInstGelCacheId,
		Long SeqInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	argCallInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argCallInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argCallInstId	The GelCall key attribute of the instance generating the id.
	 */
	void deleteGelCallByCallInstIdx( Long CallInstTenantId,
		Long CallInstGelCacheId,
		Long CallInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	argPrevInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argPrevInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argPrevInstGelInstId	The GelCall key attribute of the instance generating the id.
	 */
	void deleteGelCallByPrevInstIdx( Long PrevInstTenantId,
		Long PrevInstGelCacheId,
		Long PrevInstGelInstId );

	/**
	 *	Internal use only.
	 *
	 *	@param	argNextInstTenantId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argNextInstGelCacheId	The GelCall key attribute of the instance generating the id.
	 *
	 *	@param	argNextInstGelInstId	The GelCall key attribute of the instance generating the id.
	 */
	void deleteGelCallByNextInstIdx( Long NextInstTenantId,
		Long NextInstGelCacheId,
		Long NextInstGelInstId );
}fcgenkbobj;
