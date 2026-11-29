
// Description: Java 25 in-memory RAM DbIO implementation for TSecGrpInc.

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

package server.markhome.giai.v1_1.gikb.gikbram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikb.buff.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/*
 *	GiKbRamTSecGrpIncTable in-memory RAM DbIO implementation
 *	for TSecGrpInc.
 */
public class GiKbRamTSecGrpIncTable
	implements IGiKbTSecGrpIncTable
{
	private IGiKbSchema schema;
	private Map< IGiKbTSecGrpIncPKey,
				GiKbBuffTSecGrpInc > dictByPKey
		= new HashMap< IGiKbTSecGrpIncPKey,
				GiKbBuffTSecGrpInc >();
	private Map< GiKbBuffTSecGrpIncByTenantIdxKey,
				Map< GiKbBuffTSecGrpIncPKey,
					GiKbBuffTSecGrpInc >> dictByTenantIdx
		= new HashMap< GiKbBuffTSecGrpIncByTenantIdxKey,
				Map< GiKbBuffTSecGrpIncPKey,
					GiKbBuffTSecGrpInc >>();
	private Map< GiKbBuffTSecGrpIncByGroupIdxKey,
				Map< GiKbBuffTSecGrpIncPKey,
					GiKbBuffTSecGrpInc >> dictByGroupIdx
		= new HashMap< GiKbBuffTSecGrpIncByGroupIdxKey,
				Map< GiKbBuffTSecGrpIncPKey,
					GiKbBuffTSecGrpInc >>();
	private Map< GiKbBuffTSecGrpIncByIncludeIdxKey,
				Map< GiKbBuffTSecGrpIncPKey,
					GiKbBuffTSecGrpInc >> dictByIncludeIdx
		= new HashMap< GiKbBuffTSecGrpIncByIncludeIdxKey,
				Map< GiKbBuffTSecGrpIncPKey,
					GiKbBuffTSecGrpInc >>();
	private Map< GiKbBuffTSecGrpIncByUIncludeIdxKey,
			GiKbBuffTSecGrpInc > dictByUIncludeIdx
		= new HashMap< GiKbBuffTSecGrpIncByUIncludeIdxKey,
			GiKbBuffTSecGrpInc >();

	public GiKbRamTSecGrpIncTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffTSecGrpInc ensureRec(IGiKbTSecGrpInc rec) {
		return (((GiKbBuffTSecGrpIncFactoryService)(schema.getGiKbBuffFactory().getFactoryTSecGrpInc())).ensureRec(rec));
	}

	@Override
	public IGiKbTSecGrpInc createTSecGrpInc( IGiKbAuthorization Authorization,
		IGiKbTSecGrpInc iBuff )
	{
		final String S_ProcName = "createTSecGrpInc";
		
		GiKbBuffTSecGrpInc Buff = (GiKbBuffTSecGrpInc)ensureRec(iBuff);
		GiKbBuffTSecGrpIncPKey pkey = (GiKbBuffTSecGrpIncPKey)(schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newPKey());
		pkey.setRequiredTenantId(Buff.getRequiredTenantId());
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredTSecGrpIncId( schema.nextTSecGrpIncIdGen() );
		Buff.setRequiredOwnerTenant( pkey.getRequiredTenantId() );
		Buff.setRequiredTenantId( pkey.getRequiredTenantId() );
		Buff.setRequiredTSecGrpIncId( pkey.getRequiredTSecGrpIncId() );
		GiKbBuffTSecGrpIncByTenantIdxKey keyTenantIdx = (GiKbBuffTSecGrpIncByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		GiKbBuffTSecGrpIncByGroupIdxKey keyGroupIdx = (GiKbBuffTSecGrpIncByGroupIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByGroupIdxKey();
		keyGroupIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyGroupIdx.setRequiredTSecGroupId( Buff.getRequiredTSecGroupId() );

		GiKbBuffTSecGrpIncByIncludeIdxKey keyIncludeIdx = (GiKbBuffTSecGrpIncByIncludeIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByIncludeIdxKey();
		keyIncludeIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyIncludeIdx.setRequiredIncludeGroupId( Buff.getRequiredIncludeGroupId() );

		GiKbBuffTSecGrpIncByUIncludeIdxKey keyUIncludeIdx = (GiKbBuffTSecGrpIncByUIncludeIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByUIncludeIdxKey();
		keyUIncludeIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyUIncludeIdx.setRequiredTSecGroupId( Buff.getRequiredTSecGroupId() );
		keyUIncludeIdx.setRequiredIncludeGroupId( Buff.getRequiredIncludeGroupId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUIncludeIdx.containsKey( keyUIncludeIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"TSecGrpIncUIncludeIdx",
				"TSecGrpIncUIncludeIdx",
				keyUIncludeIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Owner",
						"Owner",
						"TSecGrpIncTenant",
						"TSecGrpIncTenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTSecGroup().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredTSecGroupId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"TSecGrpIncGroup",
						"TSecGrpIncGroup",
						"TSecGroup",
						"TSecGroup",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		Map< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc > subdictGroupIdx;
		if( dictByGroupIdx.containsKey( keyGroupIdx ) ) {
			subdictGroupIdx = dictByGroupIdx.get( keyGroupIdx );
		}
		else {
			subdictGroupIdx = new HashMap< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc >();
			dictByGroupIdx.put( keyGroupIdx, subdictGroupIdx );
		}
		subdictGroupIdx.put( pkey, Buff );

		Map< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc > subdictIncludeIdx;
		if( dictByIncludeIdx.containsKey( keyIncludeIdx ) ) {
			subdictIncludeIdx = dictByIncludeIdx.get( keyIncludeIdx );
		}
		else {
			subdictIncludeIdx = new HashMap< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc >();
			dictByIncludeIdx.put( keyIncludeIdx, subdictIncludeIdx );
		}
		subdictIncludeIdx.put( pkey, Buff );

		dictByUIncludeIdx.put( keyUIncludeIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbTSecGrpInc.CLASS_CODE) {
				GiKbBuffTSecGrpInc retbuff = ((GiKbBuffTSecGrpInc)(schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbTSecGrpInc readDerived( IGiKbAuthorization Authorization,
		long TenantId,
		long TSecGrpIncId )
	{
		{	$implCommaIJavaOptAtomType$ testTenantId = TenantId;
			if (testTenantId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testTSecGrpIncId = TSecGrpIncId;
			if (testTSecGrpIncId == null) {
				return( null );
			}
		}
		GiKbBuffTSecGrpIncPKey key = (GiKbBuffTSecGrpIncPKey)(schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGrpIncId( TSecGrpIncId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbTSecGrpInc readDerived( IGiKbAuthorization Authorization,
		IGiKbTSecGrpIncPKey PKey )
	{
		final String S_ProcName = "GiKbRamTSecGrpInc.readDerived";
		GiKbBuffTSecGrpIncPKey key = (GiKbBuffTSecGrpIncPKey)(schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredTSecGrpIncId( PKey.getRequiredTSecGrpIncId() );
		IGiKbTSecGrpInc buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTSecGrpInc lockDerived( IGiKbAuthorization Authorization,
		IGiKbTSecGrpIncPKey PKey )
	{
		final String S_ProcName = "GiKbRamTSecGrpInc.lockDerived";
		GiKbBuffTSecGrpIncPKey key = (GiKbBuffTSecGrpIncPKey)(schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredTSecGrpIncId( PKey.getRequiredTSecGrpIncId() );
		IGiKbTSecGrpInc buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTSecGrpInc[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamTSecGrpInc.readAllDerived";
		IGiKbTSecGrpInc[] retList = new IGiKbTSecGrpInc[ dictByPKey.values().size() ];
		Iterator< GiKbBuffTSecGrpInc > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbTSecGrpInc[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamTSecGrpInc.readDerivedByTenantIdx";
		GiKbBuffTSecGrpIncByTenantIdxKey key = (GiKbBuffTSecGrpIncByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByTenantIdxKey();

		key.setRequiredTenantId( TenantId );
		IGiKbTSecGrpInc[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new IGiKbTSecGrpInc[ subdictTenantIdx.size() ];
			Iterator< GiKbBuffTSecGrpInc > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc > subdictTenantIdx
				= new HashMap< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new IGiKbTSecGrpInc[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbTSecGrpInc[] readDerivedByGroupIdx( IGiKbAuthorization Authorization,
		long TenantId,
		int TSecGroupId )
	{
		final String S_ProcName = "GiKbRamTSecGrpInc.readDerivedByGroupIdx";
		GiKbBuffTSecGrpIncByGroupIdxKey key = (GiKbBuffTSecGrpIncByGroupIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByGroupIdxKey();

		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		IGiKbTSecGrpInc[] recArray;
		if( dictByGroupIdx.containsKey( key ) ) {
			Map< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc > subdictGroupIdx
				= dictByGroupIdx.get( key );
			recArray = new IGiKbTSecGrpInc[ subdictGroupIdx.size() ];
			Iterator< GiKbBuffTSecGrpInc > iter = subdictGroupIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc > subdictGroupIdx
				= new HashMap< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc >();
			dictByGroupIdx.put( key, subdictGroupIdx );
			recArray = new IGiKbTSecGrpInc[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbTSecGrpInc[] readDerivedByIncludeIdx( IGiKbAuthorization Authorization,
		long TenantId,
		int IncludeGroupId )
	{
		final String S_ProcName = "GiKbRamTSecGrpInc.readDerivedByIncludeIdx";
		GiKbBuffTSecGrpIncByIncludeIdxKey key = (GiKbBuffTSecGrpIncByIncludeIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByIncludeIdxKey();

		key.setRequiredTenantId( TenantId );
		key.setRequiredIncludeGroupId( IncludeGroupId );
		IGiKbTSecGrpInc[] recArray;
		if( dictByIncludeIdx.containsKey( key ) ) {
			Map< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc > subdictIncludeIdx
				= dictByIncludeIdx.get( key );
			recArray = new IGiKbTSecGrpInc[ subdictIncludeIdx.size() ];
			Iterator< GiKbBuffTSecGrpInc > iter = subdictIncludeIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc > subdictIncludeIdx
				= new HashMap< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc >();
			dictByIncludeIdx.put( key, subdictIncludeIdx );
			recArray = new IGiKbTSecGrpInc[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbTSecGrpInc readDerivedByUIncludeIdx( IGiKbAuthorization Authorization,
		long TenantId,
		int TSecGroupId,
		int IncludeGroupId )
	{
		final String S_ProcName = "GiKbRamTSecGrpInc.readDerivedByUIncludeIdx";
		GiKbBuffTSecGrpIncByUIncludeIdxKey key = (GiKbBuffTSecGrpIncByUIncludeIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByUIncludeIdxKey();

		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		key.setRequiredIncludeGroupId( IncludeGroupId );
		IGiKbTSecGrpInc buff;
		if( dictByUIncludeIdx.containsKey( key ) ) {
			buff = dictByUIncludeIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTSecGrpInc readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long TSecGrpIncId )
	{
		final String S_ProcName = "GiKbRamTSecGrpInc.readDerivedByIdIdx() ";
		GiKbBuffTSecGrpIncPKey key = (GiKbBuffTSecGrpIncPKey)(schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGrpIncId( TSecGrpIncId );
		IGiKbTSecGrpInc buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTSecGrpInc readRec( IGiKbAuthorization Authorization,
		long TenantId,
		long TSecGrpIncId )
	{
		GiKbBuffTSecGrpIncPKey key = (GiKbBuffTSecGrpIncPKey)(schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGrpIncId( TSecGrpIncId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbTSecGrpInc readRec( IGiKbAuthorization Authorization,
		IGiKbTSecGrpIncPKey PKey )
	{
		final String S_ProcName = "GiKbRamTSecGrpInc.readRec";
		IGiKbTSecGrpInc buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbTSecGrpInc.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTSecGrpInc lockRec( IGiKbAuthorization Authorization,
		IGiKbTSecGrpIncPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbTSecGrpInc buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbTSecGrpInc.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTSecGrpInc[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamTSecGrpInc.readAllRec";
		IGiKbTSecGrpInc buff;
		ArrayList<IGiKbTSecGrpInc> filteredList = new ArrayList<IGiKbTSecGrpInc>();
		IGiKbTSecGrpInc[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbTSecGrpInc.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbTSecGrpInc[0] ) );
	}

	@Override
	public IGiKbTSecGrpInc readRecByIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long TSecGrpIncId )
	{
		final String S_ProcName = "GiKbRamTSecGrpInc.readRecByIdIdx() ";
		IGiKbTSecGrpInc buff = readDerivedByIdIdx( Authorization,
			TenantId,
			TSecGrpIncId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbTSecGrpInc.CLASS_CODE ) ) {
			return( (IGiKbTSecGrpInc)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbTSecGrpInc[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamTSecGrpInc.readRecByTenantIdx() ";
		IGiKbTSecGrpInc buff;
		ArrayList<IGiKbTSecGrpInc> filteredList = new ArrayList<IGiKbTSecGrpInc>();
		IGiKbTSecGrpInc[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbTSecGrpInc.CLASS_CODE ) ) {
				filteredList.add( (IGiKbTSecGrpInc)buff );
			}
		}
		return( filteredList.toArray( new IGiKbTSecGrpInc[0] ) );
	}

	@Override
	public IGiKbTSecGrpInc[] readRecByGroupIdx( IGiKbAuthorization Authorization,
		long TenantId,
		int TSecGroupId )
	{
		final String S_ProcName = "GiKbRamTSecGrpInc.readRecByGroupIdx() ";
		IGiKbTSecGrpInc buff;
		ArrayList<IGiKbTSecGrpInc> filteredList = new ArrayList<IGiKbTSecGrpInc>();
		IGiKbTSecGrpInc[] buffList = readDerivedByGroupIdx( Authorization,
			TenantId,
			TSecGroupId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbTSecGrpInc.CLASS_CODE ) ) {
				filteredList.add( (IGiKbTSecGrpInc)buff );
			}
		}
		return( filteredList.toArray( new IGiKbTSecGrpInc[0] ) );
	}

	@Override
	public IGiKbTSecGrpInc[] readRecByIncludeIdx( IGiKbAuthorization Authorization,
		long TenantId,
		int IncludeGroupId )
	{
		final String S_ProcName = "GiKbRamTSecGrpInc.readRecByIncludeIdx() ";
		IGiKbTSecGrpInc buff;
		ArrayList<IGiKbTSecGrpInc> filteredList = new ArrayList<IGiKbTSecGrpInc>();
		IGiKbTSecGrpInc[] buffList = readDerivedByIncludeIdx( Authorization,
			TenantId,
			IncludeGroupId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbTSecGrpInc.CLASS_CODE ) ) {
				filteredList.add( (IGiKbTSecGrpInc)buff );
			}
		}
		return( filteredList.toArray( new IGiKbTSecGrpInc[0] ) );
	}

	@Override
	public IGiKbTSecGrpInc readRecByUIncludeIdx( IGiKbAuthorization Authorization,
		long TenantId,
		int TSecGroupId,
		int IncludeGroupId )
	{
		final String S_ProcName = "GiKbRamTSecGrpInc.readRecByUIncludeIdx() ";
		IGiKbTSecGrpInc buff = readDerivedByUIncludeIdx( Authorization,
			TenantId,
			TSecGroupId,
			IncludeGroupId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbTSecGrpInc.CLASS_CODE ) ) {
			return( (IGiKbTSecGrpInc)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbTSecGrpInc updateTSecGrpInc( IGiKbAuthorization Authorization,
		IGiKbTSecGrpInc iBuff )
	{
		GiKbBuffTSecGrpInc Buff = (GiKbBuffTSecGrpInc)ensureRec(iBuff);
		GiKbBuffTSecGrpIncPKey pkey = (GiKbBuffTSecGrpIncPKey)(schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newPKey());
		pkey = (GiKbBuffTSecGrpIncPKey)Buff.getPKey();
		GiKbBuffTSecGrpInc existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateTSecGrpInc",
				"Existing record not found",
				"Existing record not found",
				"TSecGrpInc",
				"TSecGrpInc",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateTSecGrpInc",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffTSecGrpIncByTenantIdxKey existingKeyTenantIdx = (GiKbBuffTSecGrpIncByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		GiKbBuffTSecGrpIncByTenantIdxKey newKeyTenantIdx = (GiKbBuffTSecGrpIncByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		GiKbBuffTSecGrpIncByGroupIdxKey existingKeyGroupIdx = (GiKbBuffTSecGrpIncByGroupIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByGroupIdxKey();
		existingKeyGroupIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyGroupIdx.setRequiredTSecGroupId( existing.getRequiredTSecGroupId() );

		GiKbBuffTSecGrpIncByGroupIdxKey newKeyGroupIdx = (GiKbBuffTSecGrpIncByGroupIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByGroupIdxKey();
		newKeyGroupIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyGroupIdx.setRequiredTSecGroupId( Buff.getRequiredTSecGroupId() );

		GiKbBuffTSecGrpIncByIncludeIdxKey existingKeyIncludeIdx = (GiKbBuffTSecGrpIncByIncludeIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByIncludeIdxKey();
		existingKeyIncludeIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyIncludeIdx.setRequiredIncludeGroupId( existing.getRequiredIncludeGroupId() );

		GiKbBuffTSecGrpIncByIncludeIdxKey newKeyIncludeIdx = (GiKbBuffTSecGrpIncByIncludeIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByIncludeIdxKey();
		newKeyIncludeIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyIncludeIdx.setRequiredIncludeGroupId( Buff.getRequiredIncludeGroupId() );

		GiKbBuffTSecGrpIncByUIncludeIdxKey existingKeyUIncludeIdx = (GiKbBuffTSecGrpIncByUIncludeIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByUIncludeIdxKey();
		existingKeyUIncludeIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyUIncludeIdx.setRequiredTSecGroupId( existing.getRequiredTSecGroupId() );
		existingKeyUIncludeIdx.setRequiredIncludeGroupId( existing.getRequiredIncludeGroupId() );

		GiKbBuffTSecGrpIncByUIncludeIdxKey newKeyUIncludeIdx = (GiKbBuffTSecGrpIncByUIncludeIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByUIncludeIdxKey();
		newKeyUIncludeIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyUIncludeIdx.setRequiredTSecGroupId( Buff.getRequiredTSecGroupId() );
		newKeyUIncludeIdx.setRequiredIncludeGroupId( Buff.getRequiredIncludeGroupId() );

		// Check unique indexes

		if( ! existingKeyUIncludeIdx.equals( newKeyUIncludeIdx ) ) {
			if( dictByUIncludeIdx.containsKey( newKeyUIncludeIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateTSecGrpInc",
					"TSecGrpIncUIncludeIdx",
					"TSecGrpIncUIncludeIdx",
					newKeyUIncludeIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateTSecGrpInc",
						"Owner",
						"Owner",
						"TSecGrpIncTenant",
						"TSecGrpIncTenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTSecGroup().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredTSecGroupId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateTSecGrpInc",
						"Container",
						"Container",
						"TSecGrpIncGroup",
						"TSecGrpIncGroup",
						"TSecGroup",
						"TSecGroup",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByTenantIdx.get( existingKeyTenantIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTenantIdx.containsKey( newKeyTenantIdx ) ) {
			subdict = dictByTenantIdx.get( newKeyTenantIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc >();
			dictByTenantIdx.put( newKeyTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByGroupIdx.get( existingKeyGroupIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByGroupIdx.containsKey( newKeyGroupIdx ) ) {
			subdict = dictByGroupIdx.get( newKeyGroupIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc >();
			dictByGroupIdx.put( newKeyGroupIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByIncludeIdx.get( existingKeyIncludeIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByIncludeIdx.containsKey( newKeyIncludeIdx ) ) {
			subdict = dictByIncludeIdx.get( newKeyIncludeIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc >();
			dictByIncludeIdx.put( newKeyIncludeIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUIncludeIdx.remove( existingKeyUIncludeIdx );
		dictByUIncludeIdx.put( newKeyUIncludeIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteTSecGrpInc( IGiKbAuthorization Authorization,
		IGiKbTSecGrpInc iBuff )
	{
		final String S_ProcName = "GiKbRamTSecGrpIncTable.deleteTSecGrpInc() ";
		GiKbBuffTSecGrpInc Buff = (GiKbBuffTSecGrpInc)ensureRec(iBuff);
		int classCode;
		GiKbBuffTSecGrpIncPKey pkey = (GiKbBuffTSecGrpIncPKey)(Buff.getPKey());
		GiKbBuffTSecGrpInc existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteTSecGrpInc",
				pkey );
		}
		GiKbBuffTSecGrpIncByTenantIdxKey keyTenantIdx = (GiKbBuffTSecGrpIncByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		GiKbBuffTSecGrpIncByGroupIdxKey keyGroupIdx = (GiKbBuffTSecGrpIncByGroupIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByGroupIdxKey();
		keyGroupIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyGroupIdx.setRequiredTSecGroupId( existing.getRequiredTSecGroupId() );

		GiKbBuffTSecGrpIncByIncludeIdxKey keyIncludeIdx = (GiKbBuffTSecGrpIncByIncludeIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByIncludeIdxKey();
		keyIncludeIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyIncludeIdx.setRequiredIncludeGroupId( existing.getRequiredIncludeGroupId() );

		GiKbBuffTSecGrpIncByUIncludeIdxKey keyUIncludeIdx = (GiKbBuffTSecGrpIncByUIncludeIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByUIncludeIdxKey();
		keyUIncludeIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyUIncludeIdx.setRequiredTSecGroupId( existing.getRequiredTSecGroupId() );
		keyUIncludeIdx.setRequiredIncludeGroupId( existing.getRequiredIncludeGroupId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffTSecGrpIncPKey, GiKbBuffTSecGrpInc > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		subdict = dictByGroupIdx.get( keyGroupIdx );
		subdict.remove( pkey );

		subdict = dictByIncludeIdx.get( keyIncludeIdx );
		subdict.remove( pkey );

		dictByUIncludeIdx.remove( keyUIncludeIdx );

	}
	@Override
	public void deleteTSecGrpIncByIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long TSecGrpIncId )
	{
		GiKbBuffTSecGrpIncPKey key = (GiKbBuffTSecGrpIncPKey)(schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGrpIncId( TSecGrpIncId );
		deleteTSecGrpIncByIdIdx( Authorization, key );
	}

	@Override
	public void deleteTSecGrpIncByIdIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGrpIncPKey PKey )
	{
		GiKbBuffTSecGrpIncPKey key = (GiKbBuffTSecGrpIncPKey)(schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredTSecGrpIncId( PKey.getRequiredTSecGrpIncId() );
		GiKbBuffTSecGrpIncPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffTSecGrpInc cur;
		LinkedList<GiKbBuffTSecGrpInc> matchSet = new LinkedList<GiKbBuffTSecGrpInc>();
		Iterator<GiKbBuffTSecGrpInc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTSecGrpInc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTSecGrpInc)(schema.getTableTSecGrpInc().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredTSecGrpIncId() ));
			deleteTSecGrpInc( Authorization, cur );
		}
	}

	@Override
	public void deleteTSecGrpIncByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffTSecGrpIncByTenantIdxKey key = (GiKbBuffTSecGrpIncByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteTSecGrpIncByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteTSecGrpIncByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGrpIncByTenantIdxKey argKey )
	{
		GiKbBuffTSecGrpInc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffTSecGrpInc> matchSet = new LinkedList<GiKbBuffTSecGrpInc>();
		Iterator<GiKbBuffTSecGrpInc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTSecGrpInc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTSecGrpInc)(schema.getTableTSecGrpInc().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredTSecGrpIncId() ));
			deleteTSecGrpInc( Authorization, cur );
		}
	}

	@Override
	public void deleteTSecGrpIncByGroupIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		int argTSecGroupId )
	{
		GiKbBuffTSecGrpIncByGroupIdxKey key = (GiKbBuffTSecGrpIncByGroupIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByGroupIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredTSecGroupId( argTSecGroupId );
		deleteTSecGrpIncByGroupIdx( Authorization, key );
	}

	@Override
	public void deleteTSecGrpIncByGroupIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGrpIncByGroupIdxKey argKey )
	{
		GiKbBuffTSecGrpInc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffTSecGrpInc> matchSet = new LinkedList<GiKbBuffTSecGrpInc>();
		Iterator<GiKbBuffTSecGrpInc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTSecGrpInc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTSecGrpInc)(schema.getTableTSecGrpInc().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredTSecGrpIncId() ));
			deleteTSecGrpInc( Authorization, cur );
		}
	}

	@Override
	public void deleteTSecGrpIncByIncludeIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		int argIncludeGroupId )
	{
		GiKbBuffTSecGrpIncByIncludeIdxKey key = (GiKbBuffTSecGrpIncByIncludeIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByIncludeIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredIncludeGroupId( argIncludeGroupId );
		deleteTSecGrpIncByIncludeIdx( Authorization, key );
	}

	@Override
	public void deleteTSecGrpIncByIncludeIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGrpIncByIncludeIdxKey argKey )
	{
		GiKbBuffTSecGrpInc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffTSecGrpInc> matchSet = new LinkedList<GiKbBuffTSecGrpInc>();
		Iterator<GiKbBuffTSecGrpInc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTSecGrpInc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTSecGrpInc)(schema.getTableTSecGrpInc().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredTSecGrpIncId() ));
			deleteTSecGrpInc( Authorization, cur );
		}
	}

	@Override
	public void deleteTSecGrpIncByUIncludeIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		int argTSecGroupId,
		int argIncludeGroupId )
	{
		GiKbBuffTSecGrpIncByUIncludeIdxKey key = (GiKbBuffTSecGrpIncByUIncludeIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpInc().newByUIncludeIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredTSecGroupId( argTSecGroupId );
		key.setRequiredIncludeGroupId( argIncludeGroupId );
		deleteTSecGrpIncByUIncludeIdx( Authorization, key );
	}

	@Override
	public void deleteTSecGrpIncByUIncludeIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGrpIncByUIncludeIdxKey argKey )
	{
		GiKbBuffTSecGrpInc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffTSecGrpInc> matchSet = new LinkedList<GiKbBuffTSecGrpInc>();
		Iterator<GiKbBuffTSecGrpInc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTSecGrpInc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTSecGrpInc)(schema.getTableTSecGrpInc().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredTSecGrpIncId() ));
			deleteTSecGrpInc( Authorization, cur );
		}
	}
}
