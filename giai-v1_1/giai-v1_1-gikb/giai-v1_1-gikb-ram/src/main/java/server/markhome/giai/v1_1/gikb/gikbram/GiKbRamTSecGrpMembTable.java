
// Description: Java 25 in-memory RAM DbIO implementation for TSecGrpMemb.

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
 *	GiKbRamTSecGrpMembTable in-memory RAM DbIO implementation
 *	for TSecGrpMemb.
 */
public class GiKbRamTSecGrpMembTable
	implements IGiKbTSecGrpMembTable
{
	private IGiKbSchema schema;
	private Map< IGiKbTSecGrpMembPKey,
				GiKbBuffTSecGrpMemb > dictByPKey
		= new HashMap< IGiKbTSecGrpMembPKey,
				GiKbBuffTSecGrpMemb >();
	private Map< GiKbBuffTSecGrpMembByTenantIdxKey,
				Map< GiKbBuffTSecGrpMembPKey,
					GiKbBuffTSecGrpMemb >> dictByTenantIdx
		= new HashMap< GiKbBuffTSecGrpMembByTenantIdxKey,
				Map< GiKbBuffTSecGrpMembPKey,
					GiKbBuffTSecGrpMemb >>();
	private Map< GiKbBuffTSecGrpMembByGroupIdxKey,
				Map< GiKbBuffTSecGrpMembPKey,
					GiKbBuffTSecGrpMemb >> dictByGroupIdx
		= new HashMap< GiKbBuffTSecGrpMembByGroupIdxKey,
				Map< GiKbBuffTSecGrpMembPKey,
					GiKbBuffTSecGrpMemb >>();
	private Map< GiKbBuffTSecGrpMembByUserIdxKey,
				Map< GiKbBuffTSecGrpMembPKey,
					GiKbBuffTSecGrpMemb >> dictByUserIdx
		= new HashMap< GiKbBuffTSecGrpMembByUserIdxKey,
				Map< GiKbBuffTSecGrpMembPKey,
					GiKbBuffTSecGrpMemb >>();
	private Map< GiKbBuffTSecGrpMembByUUserIdxKey,
			GiKbBuffTSecGrpMemb > dictByUUserIdx
		= new HashMap< GiKbBuffTSecGrpMembByUUserIdxKey,
			GiKbBuffTSecGrpMemb >();

	public GiKbRamTSecGrpMembTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffTSecGrpMemb ensureRec(IGiKbTSecGrpMemb rec) {
		return (((GiKbBuffTSecGrpMembFactoryService)(schema.getGiKbBuffFactory().getFactoryTSecGrpMemb())).ensureRec(rec));
	}

	@Override
	public IGiKbTSecGrpMemb createTSecGrpMemb( IGiKbAuthorization Authorization,
		IGiKbTSecGrpMemb iBuff )
	{
		final String S_ProcName = "createTSecGrpMemb";
		
		GiKbBuffTSecGrpMemb Buff = (GiKbBuffTSecGrpMemb)ensureRec(iBuff);
		GiKbBuffTSecGrpMembPKey pkey = (GiKbBuffTSecGrpMembPKey)(schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newPKey());
		pkey.setRequiredTenantId(Buff.getRequiredTenantId());
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredTSecGrpMembId( schema.nextTSecGrpMembIdGen() );
		Buff.setRequiredOwnerTenant( pkey.getRequiredTenantId() );
		Buff.setRequiredTenantId( pkey.getRequiredTenantId() );
		Buff.setRequiredTSecGrpMembId( pkey.getRequiredTSecGrpMembId() );
		GiKbBuffTSecGrpMembByTenantIdxKey keyTenantIdx = (GiKbBuffTSecGrpMembByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		GiKbBuffTSecGrpMembByGroupIdxKey keyGroupIdx = (GiKbBuffTSecGrpMembByGroupIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByGroupIdxKey();
		keyGroupIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyGroupIdx.setRequiredTSecGroupId( Buff.getRequiredTSecGroupId() );

		GiKbBuffTSecGrpMembByUserIdxKey keyUserIdx = (GiKbBuffTSecGrpMembByUserIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByUserIdxKey();
		keyUserIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );

		GiKbBuffTSecGrpMembByUUserIdxKey keyUUserIdx = (GiKbBuffTSecGrpMembByUUserIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByUUserIdxKey();
		keyUUserIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyUUserIdx.setRequiredTSecGroupId( Buff.getRequiredTSecGroupId() );
		keyUUserIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUUserIdx.containsKey( keyUUserIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"TSecGrpMembUUserIdx",
				"TSecGrpMembUUserIdx",
				keyUUserIdx );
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
						"TSecGrpMembTenant",
						"TSecGrpMembTenant",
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
						"TSecGrpMembGroup",
						"TSecGrpMembGroup",
						"TSecGroup",
						"TSecGroup",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		Map< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb > subdictGroupIdx;
		if( dictByGroupIdx.containsKey( keyGroupIdx ) ) {
			subdictGroupIdx = dictByGroupIdx.get( keyGroupIdx );
		}
		else {
			subdictGroupIdx = new HashMap< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb >();
			dictByGroupIdx.put( keyGroupIdx, subdictGroupIdx );
		}
		subdictGroupIdx.put( pkey, Buff );

		Map< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb > subdictUserIdx;
		if( dictByUserIdx.containsKey( keyUserIdx ) ) {
			subdictUserIdx = dictByUserIdx.get( keyUserIdx );
		}
		else {
			subdictUserIdx = new HashMap< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb >();
			dictByUserIdx.put( keyUserIdx, subdictUserIdx );
		}
		subdictUserIdx.put( pkey, Buff );

		dictByUUserIdx.put( keyUUserIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbTSecGrpMemb.CLASS_CODE) {
				GiKbBuffTSecGrpMemb retbuff = ((GiKbBuffTSecGrpMemb)(schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbTSecGrpMemb readDerived( IGiKbAuthorization Authorization,
		long TenantId,
		long TSecGrpMembId )
	{
		{	$implCommaIJavaOptAtomType$ testTenantId = TenantId;
			if (testTenantId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testTSecGrpMembId = TSecGrpMembId;
			if (testTSecGrpMembId == null) {
				return( null );
			}
		}
		GiKbBuffTSecGrpMembPKey key = (GiKbBuffTSecGrpMembPKey)(schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGrpMembId( TSecGrpMembId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbTSecGrpMemb readDerived( IGiKbAuthorization Authorization,
		IGiKbTSecGrpMembPKey PKey )
	{
		final String S_ProcName = "GiKbRamTSecGrpMemb.readDerived";
		GiKbBuffTSecGrpMembPKey key = (GiKbBuffTSecGrpMembPKey)(schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredTSecGrpMembId( PKey.getRequiredTSecGrpMembId() );
		IGiKbTSecGrpMemb buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTSecGrpMemb lockDerived( IGiKbAuthorization Authorization,
		IGiKbTSecGrpMembPKey PKey )
	{
		final String S_ProcName = "GiKbRamTSecGrpMemb.lockDerived";
		GiKbBuffTSecGrpMembPKey key = (GiKbBuffTSecGrpMembPKey)(schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredTSecGrpMembId( PKey.getRequiredTSecGrpMembId() );
		IGiKbTSecGrpMemb buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTSecGrpMemb[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamTSecGrpMemb.readAllDerived";
		IGiKbTSecGrpMemb[] retList = new IGiKbTSecGrpMemb[ dictByPKey.values().size() ];
		Iterator< GiKbBuffTSecGrpMemb > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbTSecGrpMemb[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamTSecGrpMemb.readDerivedByTenantIdx";
		GiKbBuffTSecGrpMembByTenantIdxKey key = (GiKbBuffTSecGrpMembByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByTenantIdxKey();

		key.setRequiredTenantId( TenantId );
		IGiKbTSecGrpMemb[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new IGiKbTSecGrpMemb[ subdictTenantIdx.size() ];
			Iterator< GiKbBuffTSecGrpMemb > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb > subdictTenantIdx
				= new HashMap< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new IGiKbTSecGrpMemb[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbTSecGrpMemb[] readDerivedByGroupIdx( IGiKbAuthorization Authorization,
		long TenantId,
		int TSecGroupId )
	{
		final String S_ProcName = "GiKbRamTSecGrpMemb.readDerivedByGroupIdx";
		GiKbBuffTSecGrpMembByGroupIdxKey key = (GiKbBuffTSecGrpMembByGroupIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByGroupIdxKey();

		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		IGiKbTSecGrpMemb[] recArray;
		if( dictByGroupIdx.containsKey( key ) ) {
			Map< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb > subdictGroupIdx
				= dictByGroupIdx.get( key );
			recArray = new IGiKbTSecGrpMemb[ subdictGroupIdx.size() ];
			Iterator< GiKbBuffTSecGrpMemb > iter = subdictGroupIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb > subdictGroupIdx
				= new HashMap< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb >();
			dictByGroupIdx.put( key, subdictGroupIdx );
			recArray = new IGiKbTSecGrpMemb[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbTSecGrpMemb[] readDerivedByUserIdx( IGiKbAuthorization Authorization,
		UUID SecUserId )
	{
		final String S_ProcName = "GiKbRamTSecGrpMemb.readDerivedByUserIdx";
		GiKbBuffTSecGrpMembByUserIdxKey key = (GiKbBuffTSecGrpMembByUserIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByUserIdxKey();

		key.setRequiredSecUserId( SecUserId );
		IGiKbTSecGrpMemb[] recArray;
		if( dictByUserIdx.containsKey( key ) ) {
			Map< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb > subdictUserIdx
				= dictByUserIdx.get( key );
			recArray = new IGiKbTSecGrpMemb[ subdictUserIdx.size() ];
			Iterator< GiKbBuffTSecGrpMemb > iter = subdictUserIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb > subdictUserIdx
				= new HashMap< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb >();
			dictByUserIdx.put( key, subdictUserIdx );
			recArray = new IGiKbTSecGrpMemb[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbTSecGrpMemb readDerivedByUUserIdx( IGiKbAuthorization Authorization,
		long TenantId,
		int TSecGroupId,
		UUID SecUserId )
	{
		final String S_ProcName = "GiKbRamTSecGrpMemb.readDerivedByUUserIdx";
		GiKbBuffTSecGrpMembByUUserIdxKey key = (GiKbBuffTSecGrpMembByUUserIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByUUserIdxKey();

		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		key.setRequiredSecUserId( SecUserId );
		IGiKbTSecGrpMemb buff;
		if( dictByUUserIdx.containsKey( key ) ) {
			buff = dictByUUserIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTSecGrpMemb readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long TSecGrpMembId )
	{
		final String S_ProcName = "GiKbRamTSecGrpMemb.readDerivedByIdIdx() ";
		GiKbBuffTSecGrpMembPKey key = (GiKbBuffTSecGrpMembPKey)(schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGrpMembId( TSecGrpMembId );
		IGiKbTSecGrpMemb buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTSecGrpMemb readRec( IGiKbAuthorization Authorization,
		long TenantId,
		long TSecGrpMembId )
	{
		GiKbBuffTSecGrpMembPKey key = (GiKbBuffTSecGrpMembPKey)(schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGrpMembId( TSecGrpMembId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbTSecGrpMemb readRec( IGiKbAuthorization Authorization,
		IGiKbTSecGrpMembPKey PKey )
	{
		final String S_ProcName = "GiKbRamTSecGrpMemb.readRec";
		IGiKbTSecGrpMemb buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbTSecGrpMemb.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTSecGrpMemb lockRec( IGiKbAuthorization Authorization,
		IGiKbTSecGrpMembPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbTSecGrpMemb buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbTSecGrpMemb.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTSecGrpMemb[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamTSecGrpMemb.readAllRec";
		IGiKbTSecGrpMemb buff;
		ArrayList<IGiKbTSecGrpMemb> filteredList = new ArrayList<IGiKbTSecGrpMemb>();
		IGiKbTSecGrpMemb[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbTSecGrpMemb.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbTSecGrpMemb[0] ) );
	}

	@Override
	public IGiKbTSecGrpMemb readRecByIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long TSecGrpMembId )
	{
		final String S_ProcName = "GiKbRamTSecGrpMemb.readRecByIdIdx() ";
		IGiKbTSecGrpMemb buff = readDerivedByIdIdx( Authorization,
			TenantId,
			TSecGrpMembId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbTSecGrpMemb.CLASS_CODE ) ) {
			return( (IGiKbTSecGrpMemb)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbTSecGrpMemb[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamTSecGrpMemb.readRecByTenantIdx() ";
		IGiKbTSecGrpMemb buff;
		ArrayList<IGiKbTSecGrpMemb> filteredList = new ArrayList<IGiKbTSecGrpMemb>();
		IGiKbTSecGrpMemb[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbTSecGrpMemb.CLASS_CODE ) ) {
				filteredList.add( (IGiKbTSecGrpMemb)buff );
			}
		}
		return( filteredList.toArray( new IGiKbTSecGrpMemb[0] ) );
	}

	@Override
	public IGiKbTSecGrpMemb[] readRecByGroupIdx( IGiKbAuthorization Authorization,
		long TenantId,
		int TSecGroupId )
	{
		final String S_ProcName = "GiKbRamTSecGrpMemb.readRecByGroupIdx() ";
		IGiKbTSecGrpMemb buff;
		ArrayList<IGiKbTSecGrpMemb> filteredList = new ArrayList<IGiKbTSecGrpMemb>();
		IGiKbTSecGrpMemb[] buffList = readDerivedByGroupIdx( Authorization,
			TenantId,
			TSecGroupId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbTSecGrpMemb.CLASS_CODE ) ) {
				filteredList.add( (IGiKbTSecGrpMemb)buff );
			}
		}
		return( filteredList.toArray( new IGiKbTSecGrpMemb[0] ) );
	}

	@Override
	public IGiKbTSecGrpMemb[] readRecByUserIdx( IGiKbAuthorization Authorization,
		UUID SecUserId )
	{
		final String S_ProcName = "GiKbRamTSecGrpMemb.readRecByUserIdx() ";
		IGiKbTSecGrpMemb buff;
		ArrayList<IGiKbTSecGrpMemb> filteredList = new ArrayList<IGiKbTSecGrpMemb>();
		IGiKbTSecGrpMemb[] buffList = readDerivedByUserIdx( Authorization,
			SecUserId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbTSecGrpMemb.CLASS_CODE ) ) {
				filteredList.add( (IGiKbTSecGrpMemb)buff );
			}
		}
		return( filteredList.toArray( new IGiKbTSecGrpMemb[0] ) );
	}

	@Override
	public IGiKbTSecGrpMemb readRecByUUserIdx( IGiKbAuthorization Authorization,
		long TenantId,
		int TSecGroupId,
		UUID SecUserId )
	{
		final String S_ProcName = "GiKbRamTSecGrpMemb.readRecByUUserIdx() ";
		IGiKbTSecGrpMemb buff = readDerivedByUUserIdx( Authorization,
			TenantId,
			TSecGroupId,
			SecUserId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbTSecGrpMemb.CLASS_CODE ) ) {
			return( (IGiKbTSecGrpMemb)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbTSecGrpMemb updateTSecGrpMemb( IGiKbAuthorization Authorization,
		IGiKbTSecGrpMemb iBuff )
	{
		GiKbBuffTSecGrpMemb Buff = (GiKbBuffTSecGrpMemb)ensureRec(iBuff);
		GiKbBuffTSecGrpMembPKey pkey = (GiKbBuffTSecGrpMembPKey)(schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newPKey());
		pkey = (GiKbBuffTSecGrpMembPKey)Buff.getPKey();
		GiKbBuffTSecGrpMemb existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateTSecGrpMemb",
				"Existing record not found",
				"Existing record not found",
				"TSecGrpMemb",
				"TSecGrpMemb",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateTSecGrpMemb",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffTSecGrpMembByTenantIdxKey existingKeyTenantIdx = (GiKbBuffTSecGrpMembByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		GiKbBuffTSecGrpMembByTenantIdxKey newKeyTenantIdx = (GiKbBuffTSecGrpMembByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		GiKbBuffTSecGrpMembByGroupIdxKey existingKeyGroupIdx = (GiKbBuffTSecGrpMembByGroupIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByGroupIdxKey();
		existingKeyGroupIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyGroupIdx.setRequiredTSecGroupId( existing.getRequiredTSecGroupId() );

		GiKbBuffTSecGrpMembByGroupIdxKey newKeyGroupIdx = (GiKbBuffTSecGrpMembByGroupIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByGroupIdxKey();
		newKeyGroupIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyGroupIdx.setRequiredTSecGroupId( Buff.getRequiredTSecGroupId() );

		GiKbBuffTSecGrpMembByUserIdxKey existingKeyUserIdx = (GiKbBuffTSecGrpMembByUserIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByUserIdxKey();
		existingKeyUserIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );

		GiKbBuffTSecGrpMembByUserIdxKey newKeyUserIdx = (GiKbBuffTSecGrpMembByUserIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByUserIdxKey();
		newKeyUserIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );

		GiKbBuffTSecGrpMembByUUserIdxKey existingKeyUUserIdx = (GiKbBuffTSecGrpMembByUUserIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByUUserIdxKey();
		existingKeyUUserIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyUUserIdx.setRequiredTSecGroupId( existing.getRequiredTSecGroupId() );
		existingKeyUUserIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );

		GiKbBuffTSecGrpMembByUUserIdxKey newKeyUUserIdx = (GiKbBuffTSecGrpMembByUUserIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByUUserIdxKey();
		newKeyUUserIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyUUserIdx.setRequiredTSecGroupId( Buff.getRequiredTSecGroupId() );
		newKeyUUserIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );

		// Check unique indexes

		if( ! existingKeyUUserIdx.equals( newKeyUUserIdx ) ) {
			if( dictByUUserIdx.containsKey( newKeyUUserIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateTSecGrpMemb",
					"TSecGrpMembUUserIdx",
					"TSecGrpMembUUserIdx",
					newKeyUUserIdx );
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
						"updateTSecGrpMemb",
						"Owner",
						"Owner",
						"TSecGrpMembTenant",
						"TSecGrpMembTenant",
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
						"updateTSecGrpMemb",
						"Container",
						"Container",
						"TSecGrpMembGroup",
						"TSecGrpMembGroup",
						"TSecGroup",
						"TSecGroup",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb > subdict;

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
			subdict = new HashMap< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb >();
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
			subdict = new HashMap< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb >();
			dictByGroupIdx.put( newKeyGroupIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByUserIdx.get( existingKeyUserIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByUserIdx.containsKey( newKeyUserIdx ) ) {
			subdict = dictByUserIdx.get( newKeyUserIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb >();
			dictByUserIdx.put( newKeyUserIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUUserIdx.remove( existingKeyUUserIdx );
		dictByUUserIdx.put( newKeyUUserIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteTSecGrpMemb( IGiKbAuthorization Authorization,
		IGiKbTSecGrpMemb iBuff )
	{
		final String S_ProcName = "GiKbRamTSecGrpMembTable.deleteTSecGrpMemb() ";
		GiKbBuffTSecGrpMemb Buff = (GiKbBuffTSecGrpMemb)ensureRec(iBuff);
		int classCode;
		GiKbBuffTSecGrpMembPKey pkey = (GiKbBuffTSecGrpMembPKey)(Buff.getPKey());
		GiKbBuffTSecGrpMemb existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteTSecGrpMemb",
				pkey );
		}
		GiKbBuffTSecGrpMembByTenantIdxKey keyTenantIdx = (GiKbBuffTSecGrpMembByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		GiKbBuffTSecGrpMembByGroupIdxKey keyGroupIdx = (GiKbBuffTSecGrpMembByGroupIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByGroupIdxKey();
		keyGroupIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyGroupIdx.setRequiredTSecGroupId( existing.getRequiredTSecGroupId() );

		GiKbBuffTSecGrpMembByUserIdxKey keyUserIdx = (GiKbBuffTSecGrpMembByUserIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByUserIdxKey();
		keyUserIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );

		GiKbBuffTSecGrpMembByUUserIdxKey keyUUserIdx = (GiKbBuffTSecGrpMembByUUserIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByUUserIdxKey();
		keyUUserIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyUUserIdx.setRequiredTSecGroupId( existing.getRequiredTSecGroupId() );
		keyUUserIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffTSecGrpMembPKey, GiKbBuffTSecGrpMemb > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		subdict = dictByGroupIdx.get( keyGroupIdx );
		subdict.remove( pkey );

		subdict = dictByUserIdx.get( keyUserIdx );
		subdict.remove( pkey );

		dictByUUserIdx.remove( keyUUserIdx );

	}
	@Override
	public void deleteTSecGrpMembByIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long TSecGrpMembId )
	{
		GiKbBuffTSecGrpMembPKey key = (GiKbBuffTSecGrpMembPKey)(schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGrpMembId( TSecGrpMembId );
		deleteTSecGrpMembByIdIdx( Authorization, key );
	}

	@Override
	public void deleteTSecGrpMembByIdIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGrpMembPKey PKey )
	{
		GiKbBuffTSecGrpMembPKey key = (GiKbBuffTSecGrpMembPKey)(schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredTSecGrpMembId( PKey.getRequiredTSecGrpMembId() );
		GiKbBuffTSecGrpMembPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffTSecGrpMemb cur;
		LinkedList<GiKbBuffTSecGrpMemb> matchSet = new LinkedList<GiKbBuffTSecGrpMemb>();
		Iterator<GiKbBuffTSecGrpMemb> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTSecGrpMemb> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTSecGrpMemb)(schema.getTableTSecGrpMemb().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredTSecGrpMembId() ));
			deleteTSecGrpMemb( Authorization, cur );
		}
	}

	@Override
	public void deleteTSecGrpMembByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffTSecGrpMembByTenantIdxKey key = (GiKbBuffTSecGrpMembByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteTSecGrpMembByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteTSecGrpMembByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGrpMembByTenantIdxKey argKey )
	{
		GiKbBuffTSecGrpMemb cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffTSecGrpMemb> matchSet = new LinkedList<GiKbBuffTSecGrpMemb>();
		Iterator<GiKbBuffTSecGrpMemb> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTSecGrpMemb> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTSecGrpMemb)(schema.getTableTSecGrpMemb().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredTSecGrpMembId() ));
			deleteTSecGrpMemb( Authorization, cur );
		}
	}

	@Override
	public void deleteTSecGrpMembByGroupIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		int argTSecGroupId )
	{
		GiKbBuffTSecGrpMembByGroupIdxKey key = (GiKbBuffTSecGrpMembByGroupIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByGroupIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredTSecGroupId( argTSecGroupId );
		deleteTSecGrpMembByGroupIdx( Authorization, key );
	}

	@Override
	public void deleteTSecGrpMembByGroupIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGrpMembByGroupIdxKey argKey )
	{
		GiKbBuffTSecGrpMemb cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffTSecGrpMemb> matchSet = new LinkedList<GiKbBuffTSecGrpMemb>();
		Iterator<GiKbBuffTSecGrpMemb> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTSecGrpMemb> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTSecGrpMemb)(schema.getTableTSecGrpMemb().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredTSecGrpMembId() ));
			deleteTSecGrpMemb( Authorization, cur );
		}
	}

	@Override
	public void deleteTSecGrpMembByUserIdx( IGiKbAuthorization Authorization,
		UUID argSecUserId )
	{
		GiKbBuffTSecGrpMembByUserIdxKey key = (GiKbBuffTSecGrpMembByUserIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByUserIdxKey();
		key.setRequiredSecUserId( argSecUserId );
		deleteTSecGrpMembByUserIdx( Authorization, key );
	}

	@Override
	public void deleteTSecGrpMembByUserIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGrpMembByUserIdxKey argKey )
	{
		GiKbBuffTSecGrpMemb cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffTSecGrpMemb> matchSet = new LinkedList<GiKbBuffTSecGrpMemb>();
		Iterator<GiKbBuffTSecGrpMemb> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTSecGrpMemb> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTSecGrpMemb)(schema.getTableTSecGrpMemb().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredTSecGrpMembId() ));
			deleteTSecGrpMemb( Authorization, cur );
		}
	}

	@Override
	public void deleteTSecGrpMembByUUserIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		int argTSecGroupId,
		UUID argSecUserId )
	{
		GiKbBuffTSecGrpMembByUUserIdxKey key = (GiKbBuffTSecGrpMembByUUserIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGrpMemb().newByUUserIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredTSecGroupId( argTSecGroupId );
		key.setRequiredSecUserId( argSecUserId );
		deleteTSecGrpMembByUUserIdx( Authorization, key );
	}

	@Override
	public void deleteTSecGrpMembByUUserIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGrpMembByUUserIdxKey argKey )
	{
		GiKbBuffTSecGrpMemb cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffTSecGrpMemb> matchSet = new LinkedList<GiKbBuffTSecGrpMemb>();
		Iterator<GiKbBuffTSecGrpMemb> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTSecGrpMemb> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTSecGrpMemb)(schema.getTableTSecGrpMemb().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredTSecGrpMembId() ));
			deleteTSecGrpMemb( Authorization, cur );
		}
	}
}
