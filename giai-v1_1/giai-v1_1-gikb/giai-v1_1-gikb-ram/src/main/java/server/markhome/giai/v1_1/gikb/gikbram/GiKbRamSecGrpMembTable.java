
// Description: Java 25 in-memory RAM DbIO implementation for SecGrpMemb.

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
 *	GiKbRamSecGrpMembTable in-memory RAM DbIO implementation
 *	for SecGrpMemb.
 */
public class GiKbRamSecGrpMembTable
	implements IGiKbSecGrpMembTable
{
	private IGiKbSchema schema;
	private Map< IGiKbSecGrpMembPKey,
				GiKbBuffSecGrpMemb > dictByPKey
		= new HashMap< IGiKbSecGrpMembPKey,
				GiKbBuffSecGrpMemb >();
	private Map< GiKbBuffSecGrpMembByClusterIdxKey,
				Map< GiKbBuffSecGrpMembPKey,
					GiKbBuffSecGrpMemb >> dictByClusterIdx
		= new HashMap< GiKbBuffSecGrpMembByClusterIdxKey,
				Map< GiKbBuffSecGrpMembPKey,
					GiKbBuffSecGrpMemb >>();
	private Map< GiKbBuffSecGrpMembByGroupIdxKey,
				Map< GiKbBuffSecGrpMembPKey,
					GiKbBuffSecGrpMemb >> dictByGroupIdx
		= new HashMap< GiKbBuffSecGrpMembByGroupIdxKey,
				Map< GiKbBuffSecGrpMembPKey,
					GiKbBuffSecGrpMemb >>();
	private Map< GiKbBuffSecGrpMembByUserIdxKey,
				Map< GiKbBuffSecGrpMembPKey,
					GiKbBuffSecGrpMemb >> dictByUserIdx
		= new HashMap< GiKbBuffSecGrpMembByUserIdxKey,
				Map< GiKbBuffSecGrpMembPKey,
					GiKbBuffSecGrpMemb >>();
	private Map< GiKbBuffSecGrpMembByUUserIdxKey,
			GiKbBuffSecGrpMemb > dictByUUserIdx
		= new HashMap< GiKbBuffSecGrpMembByUUserIdxKey,
			GiKbBuffSecGrpMemb >();

	public GiKbRamSecGrpMembTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffSecGrpMemb ensureRec(IGiKbSecGrpMemb rec) {
		return (((GiKbBuffSecGrpMembFactoryService)(schema.getGiKbBuffFactory().getFactorySecGrpMemb())).ensureRec(rec));
	}

	@Override
	public IGiKbSecGrpMemb createSecGrpMemb( IGiKbAuthorization Authorization,
		IGiKbSecGrpMemb iBuff )
	{
		final String S_ProcName = "createSecGrpMemb";
		
		GiKbBuffSecGrpMemb Buff = (GiKbBuffSecGrpMemb)ensureRec(iBuff);
		GiKbBuffSecGrpMembPKey pkey = (GiKbBuffSecGrpMembPKey)(schema.getGiKbBuffFactory().getFactorySecGrpMemb().newPKey());
		pkey.setRequiredClusterId(Buff.getRequiredClusterId());
		pkey.setRequiredClusterId( Buff.getRequiredClusterId() );
		pkey.setRequiredSecGrpMembId( schema.nextSecGrpMembIdGen() );
		Buff.setRequiredOwnerCluster( pkey.getRequiredClusterId() );
		Buff.setRequiredClusterId( pkey.getRequiredClusterId() );
		Buff.setRequiredSecGrpMembId( pkey.getRequiredSecGrpMembId() );
		GiKbBuffSecGrpMembByClusterIdxKey keyClusterIdx = (GiKbBuffSecGrpMembByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffSecGrpMembByGroupIdxKey keyGroupIdx = (GiKbBuffSecGrpMembByGroupIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByGroupIdxKey();
		keyGroupIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyGroupIdx.setRequiredSecGroupId( Buff.getRequiredSecGroupId() );

		GiKbBuffSecGrpMembByUserIdxKey keyUserIdx = (GiKbBuffSecGrpMembByUserIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByUserIdxKey();
		keyUserIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );

		GiKbBuffSecGrpMembByUUserIdxKey keyUUserIdx = (GiKbBuffSecGrpMembByUUserIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByUUserIdxKey();
		keyUUserIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyUUserIdx.setRequiredSecGroupId( Buff.getRequiredSecGroupId() );
		keyUUserIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUUserIdx.containsKey( keyUUserIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"SecGrpMembUUserIdx",
				"SecGrpMembUUserIdx",
				keyUUserIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableCluster().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Owner",
						"Owner",
						"SecGrpMembCluster",
						"SecGrpMembCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableSecGroup().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId(),
						Buff.getRequiredSecGroupId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"SecGrpMembGroup",
						"SecGrpMembGroup",
						"SecGroup",
						"SecGroup",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb > subdictClusterIdx;
		if( dictByClusterIdx.containsKey( keyClusterIdx ) ) {
			subdictClusterIdx = dictByClusterIdx.get( keyClusterIdx );
		}
		else {
			subdictClusterIdx = new HashMap< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb >();
			dictByClusterIdx.put( keyClusterIdx, subdictClusterIdx );
		}
		subdictClusterIdx.put( pkey, Buff );

		Map< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb > subdictGroupIdx;
		if( dictByGroupIdx.containsKey( keyGroupIdx ) ) {
			subdictGroupIdx = dictByGroupIdx.get( keyGroupIdx );
		}
		else {
			subdictGroupIdx = new HashMap< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb >();
			dictByGroupIdx.put( keyGroupIdx, subdictGroupIdx );
		}
		subdictGroupIdx.put( pkey, Buff );

		Map< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb > subdictUserIdx;
		if( dictByUserIdx.containsKey( keyUserIdx ) ) {
			subdictUserIdx = dictByUserIdx.get( keyUserIdx );
		}
		else {
			subdictUserIdx = new HashMap< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb >();
			dictByUserIdx.put( keyUserIdx, subdictUserIdx );
		}
		subdictUserIdx.put( pkey, Buff );

		dictByUUserIdx.put( keyUUserIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbSecGrpMemb.CLASS_CODE) {
				GiKbBuffSecGrpMemb retbuff = ((GiKbBuffSecGrpMemb)(schema.getGiKbBuffFactory().getFactorySecGrpMemb().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbSecGrpMemb readDerived( IGiKbAuthorization Authorization,
		long ClusterId,
		long SecGrpMembId )
	{
		{	$implCommaIJavaOptAtomType$ testClusterId = ClusterId;
			if (testClusterId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testSecGrpMembId = SecGrpMembId;
			if (testSecGrpMembId == null) {
				return( null );
			}
		}
		GiKbBuffSecGrpMembPKey key = (GiKbBuffSecGrpMembPKey)(schema.getGiKbBuffFactory().getFactorySecGrpMemb().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGrpMembId( SecGrpMembId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbSecGrpMemb readDerived( IGiKbAuthorization Authorization,
		IGiKbSecGrpMembPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecGrpMemb.readDerived";
		GiKbBuffSecGrpMembPKey key = (GiKbBuffSecGrpMembPKey)(schema.getGiKbBuffFactory().getFactorySecGrpMemb().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecGrpMembId( PKey.getRequiredSecGrpMembId() );
		IGiKbSecGrpMemb buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGrpMemb lockDerived( IGiKbAuthorization Authorization,
		IGiKbSecGrpMembPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecGrpMemb.lockDerived";
		GiKbBuffSecGrpMembPKey key = (GiKbBuffSecGrpMembPKey)(schema.getGiKbBuffFactory().getFactorySecGrpMemb().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecGrpMembId( PKey.getRequiredSecGrpMembId() );
		IGiKbSecGrpMemb buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGrpMemb[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamSecGrpMemb.readAllDerived";
		IGiKbSecGrpMemb[] retList = new IGiKbSecGrpMemb[ dictByPKey.values().size() ];
		Iterator< GiKbBuffSecGrpMemb > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbSecGrpMemb[] readDerivedByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamSecGrpMemb.readDerivedByClusterIdx";
		GiKbBuffSecGrpMembByClusterIdxKey key = (GiKbBuffSecGrpMembByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByClusterIdxKey();

		key.setRequiredClusterId( ClusterId );
		IGiKbSecGrpMemb[] recArray;
		if( dictByClusterIdx.containsKey( key ) ) {
			Map< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb > subdictClusterIdx
				= dictByClusterIdx.get( key );
			recArray = new IGiKbSecGrpMemb[ subdictClusterIdx.size() ];
			Iterator< GiKbBuffSecGrpMemb > iter = subdictClusterIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb > subdictClusterIdx
				= new HashMap< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb >();
			dictByClusterIdx.put( key, subdictClusterIdx );
			recArray = new IGiKbSecGrpMemb[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecGrpMemb[] readDerivedByGroupIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId )
	{
		final String S_ProcName = "GiKbRamSecGrpMemb.readDerivedByGroupIdx";
		GiKbBuffSecGrpMembByGroupIdxKey key = (GiKbBuffSecGrpMembByGroupIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByGroupIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		IGiKbSecGrpMemb[] recArray;
		if( dictByGroupIdx.containsKey( key ) ) {
			Map< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb > subdictGroupIdx
				= dictByGroupIdx.get( key );
			recArray = new IGiKbSecGrpMemb[ subdictGroupIdx.size() ];
			Iterator< GiKbBuffSecGrpMemb > iter = subdictGroupIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb > subdictGroupIdx
				= new HashMap< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb >();
			dictByGroupIdx.put( key, subdictGroupIdx );
			recArray = new IGiKbSecGrpMemb[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecGrpMemb[] readDerivedByUserIdx( IGiKbAuthorization Authorization,
		UUID SecUserId )
	{
		final String S_ProcName = "GiKbRamSecGrpMemb.readDerivedByUserIdx";
		GiKbBuffSecGrpMembByUserIdxKey key = (GiKbBuffSecGrpMembByUserIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByUserIdxKey();

		key.setRequiredSecUserId( SecUserId );
		IGiKbSecGrpMemb[] recArray;
		if( dictByUserIdx.containsKey( key ) ) {
			Map< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb > subdictUserIdx
				= dictByUserIdx.get( key );
			recArray = new IGiKbSecGrpMemb[ subdictUserIdx.size() ];
			Iterator< GiKbBuffSecGrpMemb > iter = subdictUserIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb > subdictUserIdx
				= new HashMap< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb >();
			dictByUserIdx.put( key, subdictUserIdx );
			recArray = new IGiKbSecGrpMemb[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecGrpMemb readDerivedByUUserIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId,
		UUID SecUserId )
	{
		final String S_ProcName = "GiKbRamSecGrpMemb.readDerivedByUUserIdx";
		GiKbBuffSecGrpMembByUUserIdxKey key = (GiKbBuffSecGrpMembByUUserIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByUUserIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		key.setRequiredSecUserId( SecUserId );
		IGiKbSecGrpMemb buff;
		if( dictByUUserIdx.containsKey( key ) ) {
			buff = dictByUUserIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGrpMemb readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		long SecGrpMembId )
	{
		final String S_ProcName = "GiKbRamSecGrpMemb.readDerivedByIdIdx() ";
		GiKbBuffSecGrpMembPKey key = (GiKbBuffSecGrpMembPKey)(schema.getGiKbBuffFactory().getFactorySecGrpMemb().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGrpMembId( SecGrpMembId );
		IGiKbSecGrpMemb buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGrpMemb readRec( IGiKbAuthorization Authorization,
		long ClusterId,
		long SecGrpMembId )
	{
		GiKbBuffSecGrpMembPKey key = (GiKbBuffSecGrpMembPKey)(schema.getGiKbBuffFactory().getFactorySecGrpMemb().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGrpMembId( SecGrpMembId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbSecGrpMemb readRec( IGiKbAuthorization Authorization,
		IGiKbSecGrpMembPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecGrpMemb.readRec";
		IGiKbSecGrpMemb buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecGrpMemb.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGrpMemb lockRec( IGiKbAuthorization Authorization,
		IGiKbSecGrpMembPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbSecGrpMemb buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecGrpMemb.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGrpMemb[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamSecGrpMemb.readAllRec";
		IGiKbSecGrpMemb buff;
		ArrayList<IGiKbSecGrpMemb> filteredList = new ArrayList<IGiKbSecGrpMemb>();
		IGiKbSecGrpMemb[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGrpMemb.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGrpMemb[0] ) );
	}

	@Override
	public IGiKbSecGrpMemb readRecByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		long SecGrpMembId )
	{
		final String S_ProcName = "GiKbRamSecGrpMemb.readRecByIdIdx() ";
		IGiKbSecGrpMemb buff = readDerivedByIdIdx( Authorization,
			ClusterId,
			SecGrpMembId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGrpMemb.CLASS_CODE ) ) {
			return( (IGiKbSecGrpMemb)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecGrpMemb[] readRecByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamSecGrpMemb.readRecByClusterIdx() ";
		IGiKbSecGrpMemb buff;
		ArrayList<IGiKbSecGrpMemb> filteredList = new ArrayList<IGiKbSecGrpMemb>();
		IGiKbSecGrpMemb[] buffList = readDerivedByClusterIdx( Authorization,
			ClusterId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGrpMemb.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecGrpMemb)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGrpMemb[0] ) );
	}

	@Override
	public IGiKbSecGrpMemb[] readRecByGroupIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId )
	{
		final String S_ProcName = "GiKbRamSecGrpMemb.readRecByGroupIdx() ";
		IGiKbSecGrpMemb buff;
		ArrayList<IGiKbSecGrpMemb> filteredList = new ArrayList<IGiKbSecGrpMemb>();
		IGiKbSecGrpMemb[] buffList = readDerivedByGroupIdx( Authorization,
			ClusterId,
			SecGroupId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGrpMemb.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecGrpMemb)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGrpMemb[0] ) );
	}

	@Override
	public IGiKbSecGrpMemb[] readRecByUserIdx( IGiKbAuthorization Authorization,
		UUID SecUserId )
	{
		final String S_ProcName = "GiKbRamSecGrpMemb.readRecByUserIdx() ";
		IGiKbSecGrpMemb buff;
		ArrayList<IGiKbSecGrpMemb> filteredList = new ArrayList<IGiKbSecGrpMemb>();
		IGiKbSecGrpMemb[] buffList = readDerivedByUserIdx( Authorization,
			SecUserId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGrpMemb.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecGrpMemb)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGrpMemb[0] ) );
	}

	@Override
	public IGiKbSecGrpMemb readRecByUUserIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId,
		UUID SecUserId )
	{
		final String S_ProcName = "GiKbRamSecGrpMemb.readRecByUUserIdx() ";
		IGiKbSecGrpMemb buff = readDerivedByUUserIdx( Authorization,
			ClusterId,
			SecGroupId,
			SecUserId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGrpMemb.CLASS_CODE ) ) {
			return( (IGiKbSecGrpMemb)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecGrpMemb updateSecGrpMemb( IGiKbAuthorization Authorization,
		IGiKbSecGrpMemb iBuff )
	{
		GiKbBuffSecGrpMemb Buff = (GiKbBuffSecGrpMemb)ensureRec(iBuff);
		GiKbBuffSecGrpMembPKey pkey = (GiKbBuffSecGrpMembPKey)(schema.getGiKbBuffFactory().getFactorySecGrpMemb().newPKey());
		pkey = (GiKbBuffSecGrpMembPKey)Buff.getPKey();
		GiKbBuffSecGrpMemb existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateSecGrpMemb",
				"Existing record not found",
				"Existing record not found",
				"SecGrpMemb",
				"SecGrpMemb",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateSecGrpMemb",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffSecGrpMembByClusterIdxKey existingKeyClusterIdx = (GiKbBuffSecGrpMembByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByClusterIdxKey();
		existingKeyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffSecGrpMembByClusterIdxKey newKeyClusterIdx = (GiKbBuffSecGrpMembByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByClusterIdxKey();
		newKeyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffSecGrpMembByGroupIdxKey existingKeyGroupIdx = (GiKbBuffSecGrpMembByGroupIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByGroupIdxKey();
		existingKeyGroupIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyGroupIdx.setRequiredSecGroupId( existing.getRequiredSecGroupId() );

		GiKbBuffSecGrpMembByGroupIdxKey newKeyGroupIdx = (GiKbBuffSecGrpMembByGroupIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByGroupIdxKey();
		newKeyGroupIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyGroupIdx.setRequiredSecGroupId( Buff.getRequiredSecGroupId() );

		GiKbBuffSecGrpMembByUserIdxKey existingKeyUserIdx = (GiKbBuffSecGrpMembByUserIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByUserIdxKey();
		existingKeyUserIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );

		GiKbBuffSecGrpMembByUserIdxKey newKeyUserIdx = (GiKbBuffSecGrpMembByUserIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByUserIdxKey();
		newKeyUserIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );

		GiKbBuffSecGrpMembByUUserIdxKey existingKeyUUserIdx = (GiKbBuffSecGrpMembByUUserIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByUUserIdxKey();
		existingKeyUUserIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyUUserIdx.setRequiredSecGroupId( existing.getRequiredSecGroupId() );
		existingKeyUUserIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );

		GiKbBuffSecGrpMembByUUserIdxKey newKeyUUserIdx = (GiKbBuffSecGrpMembByUUserIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByUUserIdxKey();
		newKeyUUserIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyUUserIdx.setRequiredSecGroupId( Buff.getRequiredSecGroupId() );
		newKeyUUserIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );

		// Check unique indexes

		if( ! existingKeyUUserIdx.equals( newKeyUUserIdx ) ) {
			if( dictByUUserIdx.containsKey( newKeyUUserIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateSecGrpMemb",
					"SecGrpMembUUserIdx",
					"SecGrpMembUUserIdx",
					newKeyUUserIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableCluster().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateSecGrpMemb",
						"Owner",
						"Owner",
						"SecGrpMembCluster",
						"SecGrpMembCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableSecGroup().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId(),
						Buff.getRequiredSecGroupId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateSecGrpMemb",
						"Container",
						"Container",
						"SecGrpMembGroup",
						"SecGrpMembGroup",
						"SecGroup",
						"SecGroup",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByClusterIdx.get( existingKeyClusterIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByClusterIdx.containsKey( newKeyClusterIdx ) ) {
			subdict = dictByClusterIdx.get( newKeyClusterIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb >();
			dictByClusterIdx.put( newKeyClusterIdx, subdict );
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
			subdict = new HashMap< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb >();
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
			subdict = new HashMap< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb >();
			dictByUserIdx.put( newKeyUserIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUUserIdx.remove( existingKeyUUserIdx );
		dictByUUserIdx.put( newKeyUUserIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteSecGrpMemb( IGiKbAuthorization Authorization,
		IGiKbSecGrpMemb iBuff )
	{
		final String S_ProcName = "GiKbRamSecGrpMembTable.deleteSecGrpMemb() ";
		GiKbBuffSecGrpMemb Buff = (GiKbBuffSecGrpMemb)ensureRec(iBuff);
		int classCode;
		GiKbBuffSecGrpMembPKey pkey = (GiKbBuffSecGrpMembPKey)(Buff.getPKey());
		GiKbBuffSecGrpMemb existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSecGrpMemb",
				pkey );
		}
		GiKbBuffSecGrpMembByClusterIdxKey keyClusterIdx = (GiKbBuffSecGrpMembByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffSecGrpMembByGroupIdxKey keyGroupIdx = (GiKbBuffSecGrpMembByGroupIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByGroupIdxKey();
		keyGroupIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyGroupIdx.setRequiredSecGroupId( existing.getRequiredSecGroupId() );

		GiKbBuffSecGrpMembByUserIdxKey keyUserIdx = (GiKbBuffSecGrpMembByUserIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByUserIdxKey();
		keyUserIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );

		GiKbBuffSecGrpMembByUUserIdxKey keyUUserIdx = (GiKbBuffSecGrpMembByUUserIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByUUserIdxKey();
		keyUUserIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUUserIdx.setRequiredSecGroupId( existing.getRequiredSecGroupId() );
		keyUUserIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffSecGrpMembPKey, GiKbBuffSecGrpMemb > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByClusterIdx.get( keyClusterIdx );
		subdict.remove( pkey );

		subdict = dictByGroupIdx.get( keyGroupIdx );
		subdict.remove( pkey );

		subdict = dictByUserIdx.get( keyUserIdx );
		subdict.remove( pkey );

		dictByUUserIdx.remove( keyUUserIdx );

	}
	@Override
	public void deleteSecGrpMembByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		long SecGrpMembId )
	{
		GiKbBuffSecGrpMembPKey key = (GiKbBuffSecGrpMembPKey)(schema.getGiKbBuffFactory().getFactorySecGrpMemb().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGrpMembId( SecGrpMembId );
		deleteSecGrpMembByIdIdx( Authorization, key );
	}

	@Override
	public void deleteSecGrpMembByIdIdx( IGiKbAuthorization Authorization,
		IGiKbSecGrpMembPKey PKey )
	{
		GiKbBuffSecGrpMembPKey key = (GiKbBuffSecGrpMembPKey)(schema.getGiKbBuffFactory().getFactorySecGrpMemb().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecGrpMembId( PKey.getRequiredSecGrpMembId() );
		GiKbBuffSecGrpMembPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffSecGrpMemb cur;
		LinkedList<GiKbBuffSecGrpMemb> matchSet = new LinkedList<GiKbBuffSecGrpMemb>();
		Iterator<GiKbBuffSecGrpMemb> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGrpMemb> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGrpMemb)(schema.getTableSecGrpMemb().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGrpMembId() ));
			deleteSecGrpMemb( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGrpMembByClusterIdx( IGiKbAuthorization Authorization,
		long argClusterId )
	{
		GiKbBuffSecGrpMembByClusterIdxKey key = (GiKbBuffSecGrpMembByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByClusterIdxKey();
		key.setRequiredClusterId( argClusterId );
		deleteSecGrpMembByClusterIdx( Authorization, key );
	}

	@Override
	public void deleteSecGrpMembByClusterIdx( IGiKbAuthorization Authorization,
		IGiKbSecGrpMembByClusterIdxKey argKey )
	{
		GiKbBuffSecGrpMemb cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGrpMemb> matchSet = new LinkedList<GiKbBuffSecGrpMemb>();
		Iterator<GiKbBuffSecGrpMemb> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGrpMemb> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGrpMemb)(schema.getTableSecGrpMemb().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGrpMembId() ));
			deleteSecGrpMemb( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGrpMembByGroupIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecGroupId )
	{
		GiKbBuffSecGrpMembByGroupIdxKey key = (GiKbBuffSecGrpMembByGroupIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByGroupIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredSecGroupId( argSecGroupId );
		deleteSecGrpMembByGroupIdx( Authorization, key );
	}

	@Override
	public void deleteSecGrpMembByGroupIdx( IGiKbAuthorization Authorization,
		IGiKbSecGrpMembByGroupIdxKey argKey )
	{
		GiKbBuffSecGrpMemb cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGrpMemb> matchSet = new LinkedList<GiKbBuffSecGrpMemb>();
		Iterator<GiKbBuffSecGrpMemb> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGrpMemb> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGrpMemb)(schema.getTableSecGrpMemb().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGrpMembId() ));
			deleteSecGrpMemb( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGrpMembByUserIdx( IGiKbAuthorization Authorization,
		UUID argSecUserId )
	{
		GiKbBuffSecGrpMembByUserIdxKey key = (GiKbBuffSecGrpMembByUserIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByUserIdxKey();
		key.setRequiredSecUserId( argSecUserId );
		deleteSecGrpMembByUserIdx( Authorization, key );
	}

	@Override
	public void deleteSecGrpMembByUserIdx( IGiKbAuthorization Authorization,
		IGiKbSecGrpMembByUserIdxKey argKey )
	{
		GiKbBuffSecGrpMemb cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGrpMemb> matchSet = new LinkedList<GiKbBuffSecGrpMemb>();
		Iterator<GiKbBuffSecGrpMemb> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGrpMemb> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGrpMemb)(schema.getTableSecGrpMemb().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGrpMembId() ));
			deleteSecGrpMemb( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGrpMembByUUserIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecGroupId,
		UUID argSecUserId )
	{
		GiKbBuffSecGrpMembByUUserIdxKey key = (GiKbBuffSecGrpMembByUUserIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpMemb().newByUUserIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredSecGroupId( argSecGroupId );
		key.setRequiredSecUserId( argSecUserId );
		deleteSecGrpMembByUUserIdx( Authorization, key );
	}

	@Override
	public void deleteSecGrpMembByUUserIdx( IGiKbAuthorization Authorization,
		IGiKbSecGrpMembByUUserIdxKey argKey )
	{
		GiKbBuffSecGrpMemb cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGrpMemb> matchSet = new LinkedList<GiKbBuffSecGrpMemb>();
		Iterator<GiKbBuffSecGrpMemb> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGrpMemb> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGrpMemb)(schema.getTableSecGrpMemb().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGrpMembId() ));
			deleteSecGrpMemb( Authorization, cur );
		}
	}
}
