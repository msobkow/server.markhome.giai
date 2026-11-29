
// Description: Java 25 in-memory RAM DbIO implementation for SecGrpInc.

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
 *	GiKbRamSecGrpIncTable in-memory RAM DbIO implementation
 *	for SecGrpInc.
 */
public class GiKbRamSecGrpIncTable
	implements IGiKbSecGrpIncTable
{
	private IGiKbSchema schema;
	private Map< IGiKbSecGrpIncPKey,
				GiKbBuffSecGrpInc > dictByPKey
		= new HashMap< IGiKbSecGrpIncPKey,
				GiKbBuffSecGrpInc >();
	private Map< GiKbBuffSecGrpIncByClusterIdxKey,
				Map< GiKbBuffSecGrpIncPKey,
					GiKbBuffSecGrpInc >> dictByClusterIdx
		= new HashMap< GiKbBuffSecGrpIncByClusterIdxKey,
				Map< GiKbBuffSecGrpIncPKey,
					GiKbBuffSecGrpInc >>();
	private Map< GiKbBuffSecGrpIncByGroupIdxKey,
				Map< GiKbBuffSecGrpIncPKey,
					GiKbBuffSecGrpInc >> dictByGroupIdx
		= new HashMap< GiKbBuffSecGrpIncByGroupIdxKey,
				Map< GiKbBuffSecGrpIncPKey,
					GiKbBuffSecGrpInc >>();
	private Map< GiKbBuffSecGrpIncByIncludeIdxKey,
				Map< GiKbBuffSecGrpIncPKey,
					GiKbBuffSecGrpInc >> dictByIncludeIdx
		= new HashMap< GiKbBuffSecGrpIncByIncludeIdxKey,
				Map< GiKbBuffSecGrpIncPKey,
					GiKbBuffSecGrpInc >>();
	private Map< GiKbBuffSecGrpIncByUIncludeIdxKey,
			GiKbBuffSecGrpInc > dictByUIncludeIdx
		= new HashMap< GiKbBuffSecGrpIncByUIncludeIdxKey,
			GiKbBuffSecGrpInc >();

	public GiKbRamSecGrpIncTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffSecGrpInc ensureRec(IGiKbSecGrpInc rec) {
		return (((GiKbBuffSecGrpIncFactoryService)(schema.getGiKbBuffFactory().getFactorySecGrpInc())).ensureRec(rec));
	}

	@Override
	public IGiKbSecGrpInc createSecGrpInc( IGiKbAuthorization Authorization,
		IGiKbSecGrpInc iBuff )
	{
		final String S_ProcName = "createSecGrpInc";
		
		GiKbBuffSecGrpInc Buff = (GiKbBuffSecGrpInc)ensureRec(iBuff);
		GiKbBuffSecGrpIncPKey pkey = (GiKbBuffSecGrpIncPKey)(schema.getGiKbBuffFactory().getFactorySecGrpInc().newPKey());
		pkey.setRequiredClusterId(Buff.getRequiredClusterId());
		pkey.setRequiredClusterId( Buff.getRequiredClusterId() );
		pkey.setRequiredSecGrpIncId( schema.nextSecGrpIncIdGen() );
		Buff.setRequiredOwnerCluster( pkey.getRequiredClusterId() );
		Buff.setRequiredClusterId( pkey.getRequiredClusterId() );
		Buff.setRequiredSecGrpIncId( pkey.getRequiredSecGrpIncId() );
		GiKbBuffSecGrpIncByClusterIdxKey keyClusterIdx = (GiKbBuffSecGrpIncByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffSecGrpIncByGroupIdxKey keyGroupIdx = (GiKbBuffSecGrpIncByGroupIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByGroupIdxKey();
		keyGroupIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyGroupIdx.setRequiredSecGroupId( Buff.getRequiredSecGroupId() );

		GiKbBuffSecGrpIncByIncludeIdxKey keyIncludeIdx = (GiKbBuffSecGrpIncByIncludeIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByIncludeIdxKey();
		keyIncludeIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyIncludeIdx.setRequiredIncludeGroupId( Buff.getRequiredIncludeGroupId() );

		GiKbBuffSecGrpIncByUIncludeIdxKey keyUIncludeIdx = (GiKbBuffSecGrpIncByUIncludeIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByUIncludeIdxKey();
		keyUIncludeIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyUIncludeIdx.setRequiredSecGroupId( Buff.getRequiredSecGroupId() );
		keyUIncludeIdx.setRequiredIncludeGroupId( Buff.getRequiredIncludeGroupId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUIncludeIdx.containsKey( keyUIncludeIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"SecGrpIncUIncludeIdx",
				"SecGrpIncUIncludeIdx",
				keyUIncludeIdx );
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
						"SecGrpIncCluster",
						"SecGrpIncCluster",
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
						"SecGrpIncGroup",
						"SecGrpIncGroup",
						"SecGroup",
						"SecGroup",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc > subdictClusterIdx;
		if( dictByClusterIdx.containsKey( keyClusterIdx ) ) {
			subdictClusterIdx = dictByClusterIdx.get( keyClusterIdx );
		}
		else {
			subdictClusterIdx = new HashMap< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc >();
			dictByClusterIdx.put( keyClusterIdx, subdictClusterIdx );
		}
		subdictClusterIdx.put( pkey, Buff );

		Map< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc > subdictGroupIdx;
		if( dictByGroupIdx.containsKey( keyGroupIdx ) ) {
			subdictGroupIdx = dictByGroupIdx.get( keyGroupIdx );
		}
		else {
			subdictGroupIdx = new HashMap< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc >();
			dictByGroupIdx.put( keyGroupIdx, subdictGroupIdx );
		}
		subdictGroupIdx.put( pkey, Buff );

		Map< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc > subdictIncludeIdx;
		if( dictByIncludeIdx.containsKey( keyIncludeIdx ) ) {
			subdictIncludeIdx = dictByIncludeIdx.get( keyIncludeIdx );
		}
		else {
			subdictIncludeIdx = new HashMap< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc >();
			dictByIncludeIdx.put( keyIncludeIdx, subdictIncludeIdx );
		}
		subdictIncludeIdx.put( pkey, Buff );

		dictByUIncludeIdx.put( keyUIncludeIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbSecGrpInc.CLASS_CODE) {
				GiKbBuffSecGrpInc retbuff = ((GiKbBuffSecGrpInc)(schema.getGiKbBuffFactory().getFactorySecGrpInc().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbSecGrpInc readDerived( IGiKbAuthorization Authorization,
		long ClusterId,
		long SecGrpIncId )
	{
		{	$implCommaIJavaOptAtomType$ testClusterId = ClusterId;
			if (testClusterId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testSecGrpIncId = SecGrpIncId;
			if (testSecGrpIncId == null) {
				return( null );
			}
		}
		GiKbBuffSecGrpIncPKey key = (GiKbBuffSecGrpIncPKey)(schema.getGiKbBuffFactory().getFactorySecGrpInc().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGrpIncId( SecGrpIncId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbSecGrpInc readDerived( IGiKbAuthorization Authorization,
		IGiKbSecGrpIncPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecGrpInc.readDerived";
		GiKbBuffSecGrpIncPKey key = (GiKbBuffSecGrpIncPKey)(schema.getGiKbBuffFactory().getFactorySecGrpInc().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecGrpIncId( PKey.getRequiredSecGrpIncId() );
		IGiKbSecGrpInc buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGrpInc lockDerived( IGiKbAuthorization Authorization,
		IGiKbSecGrpIncPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecGrpInc.lockDerived";
		GiKbBuffSecGrpIncPKey key = (GiKbBuffSecGrpIncPKey)(schema.getGiKbBuffFactory().getFactorySecGrpInc().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecGrpIncId( PKey.getRequiredSecGrpIncId() );
		IGiKbSecGrpInc buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGrpInc[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamSecGrpInc.readAllDerived";
		IGiKbSecGrpInc[] retList = new IGiKbSecGrpInc[ dictByPKey.values().size() ];
		Iterator< GiKbBuffSecGrpInc > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbSecGrpInc[] readDerivedByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamSecGrpInc.readDerivedByClusterIdx";
		GiKbBuffSecGrpIncByClusterIdxKey key = (GiKbBuffSecGrpIncByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByClusterIdxKey();

		key.setRequiredClusterId( ClusterId );
		IGiKbSecGrpInc[] recArray;
		if( dictByClusterIdx.containsKey( key ) ) {
			Map< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc > subdictClusterIdx
				= dictByClusterIdx.get( key );
			recArray = new IGiKbSecGrpInc[ subdictClusterIdx.size() ];
			Iterator< GiKbBuffSecGrpInc > iter = subdictClusterIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc > subdictClusterIdx
				= new HashMap< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc >();
			dictByClusterIdx.put( key, subdictClusterIdx );
			recArray = new IGiKbSecGrpInc[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecGrpInc[] readDerivedByGroupIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId )
	{
		final String S_ProcName = "GiKbRamSecGrpInc.readDerivedByGroupIdx";
		GiKbBuffSecGrpIncByGroupIdxKey key = (GiKbBuffSecGrpIncByGroupIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByGroupIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		IGiKbSecGrpInc[] recArray;
		if( dictByGroupIdx.containsKey( key ) ) {
			Map< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc > subdictGroupIdx
				= dictByGroupIdx.get( key );
			recArray = new IGiKbSecGrpInc[ subdictGroupIdx.size() ];
			Iterator< GiKbBuffSecGrpInc > iter = subdictGroupIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc > subdictGroupIdx
				= new HashMap< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc >();
			dictByGroupIdx.put( key, subdictGroupIdx );
			recArray = new IGiKbSecGrpInc[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecGrpInc[] readDerivedByIncludeIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int IncludeGroupId )
	{
		final String S_ProcName = "GiKbRamSecGrpInc.readDerivedByIncludeIdx";
		GiKbBuffSecGrpIncByIncludeIdxKey key = (GiKbBuffSecGrpIncByIncludeIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByIncludeIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredIncludeGroupId( IncludeGroupId );
		IGiKbSecGrpInc[] recArray;
		if( dictByIncludeIdx.containsKey( key ) ) {
			Map< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc > subdictIncludeIdx
				= dictByIncludeIdx.get( key );
			recArray = new IGiKbSecGrpInc[ subdictIncludeIdx.size() ];
			Iterator< GiKbBuffSecGrpInc > iter = subdictIncludeIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc > subdictIncludeIdx
				= new HashMap< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc >();
			dictByIncludeIdx.put( key, subdictIncludeIdx );
			recArray = new IGiKbSecGrpInc[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecGrpInc readDerivedByUIncludeIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId,
		int IncludeGroupId )
	{
		final String S_ProcName = "GiKbRamSecGrpInc.readDerivedByUIncludeIdx";
		GiKbBuffSecGrpIncByUIncludeIdxKey key = (GiKbBuffSecGrpIncByUIncludeIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByUIncludeIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		key.setRequiredIncludeGroupId( IncludeGroupId );
		IGiKbSecGrpInc buff;
		if( dictByUIncludeIdx.containsKey( key ) ) {
			buff = dictByUIncludeIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGrpInc readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		long SecGrpIncId )
	{
		final String S_ProcName = "GiKbRamSecGrpInc.readDerivedByIdIdx() ";
		GiKbBuffSecGrpIncPKey key = (GiKbBuffSecGrpIncPKey)(schema.getGiKbBuffFactory().getFactorySecGrpInc().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGrpIncId( SecGrpIncId );
		IGiKbSecGrpInc buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGrpInc readRec( IGiKbAuthorization Authorization,
		long ClusterId,
		long SecGrpIncId )
	{
		GiKbBuffSecGrpIncPKey key = (GiKbBuffSecGrpIncPKey)(schema.getGiKbBuffFactory().getFactorySecGrpInc().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGrpIncId( SecGrpIncId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbSecGrpInc readRec( IGiKbAuthorization Authorization,
		IGiKbSecGrpIncPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecGrpInc.readRec";
		IGiKbSecGrpInc buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecGrpInc.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGrpInc lockRec( IGiKbAuthorization Authorization,
		IGiKbSecGrpIncPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbSecGrpInc buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecGrpInc.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGrpInc[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamSecGrpInc.readAllRec";
		IGiKbSecGrpInc buff;
		ArrayList<IGiKbSecGrpInc> filteredList = new ArrayList<IGiKbSecGrpInc>();
		IGiKbSecGrpInc[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGrpInc.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGrpInc[0] ) );
	}

	@Override
	public IGiKbSecGrpInc readRecByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		long SecGrpIncId )
	{
		final String S_ProcName = "GiKbRamSecGrpInc.readRecByIdIdx() ";
		IGiKbSecGrpInc buff = readDerivedByIdIdx( Authorization,
			ClusterId,
			SecGrpIncId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGrpInc.CLASS_CODE ) ) {
			return( (IGiKbSecGrpInc)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecGrpInc[] readRecByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamSecGrpInc.readRecByClusterIdx() ";
		IGiKbSecGrpInc buff;
		ArrayList<IGiKbSecGrpInc> filteredList = new ArrayList<IGiKbSecGrpInc>();
		IGiKbSecGrpInc[] buffList = readDerivedByClusterIdx( Authorization,
			ClusterId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGrpInc.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecGrpInc)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGrpInc[0] ) );
	}

	@Override
	public IGiKbSecGrpInc[] readRecByGroupIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId )
	{
		final String S_ProcName = "GiKbRamSecGrpInc.readRecByGroupIdx() ";
		IGiKbSecGrpInc buff;
		ArrayList<IGiKbSecGrpInc> filteredList = new ArrayList<IGiKbSecGrpInc>();
		IGiKbSecGrpInc[] buffList = readDerivedByGroupIdx( Authorization,
			ClusterId,
			SecGroupId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGrpInc.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecGrpInc)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGrpInc[0] ) );
	}

	@Override
	public IGiKbSecGrpInc[] readRecByIncludeIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int IncludeGroupId )
	{
		final String S_ProcName = "GiKbRamSecGrpInc.readRecByIncludeIdx() ";
		IGiKbSecGrpInc buff;
		ArrayList<IGiKbSecGrpInc> filteredList = new ArrayList<IGiKbSecGrpInc>();
		IGiKbSecGrpInc[] buffList = readDerivedByIncludeIdx( Authorization,
			ClusterId,
			IncludeGroupId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGrpInc.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecGrpInc)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGrpInc[0] ) );
	}

	@Override
	public IGiKbSecGrpInc readRecByUIncludeIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId,
		int IncludeGroupId )
	{
		final String S_ProcName = "GiKbRamSecGrpInc.readRecByUIncludeIdx() ";
		IGiKbSecGrpInc buff = readDerivedByUIncludeIdx( Authorization,
			ClusterId,
			SecGroupId,
			IncludeGroupId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGrpInc.CLASS_CODE ) ) {
			return( (IGiKbSecGrpInc)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecGrpInc updateSecGrpInc( IGiKbAuthorization Authorization,
		IGiKbSecGrpInc iBuff )
	{
		GiKbBuffSecGrpInc Buff = (GiKbBuffSecGrpInc)ensureRec(iBuff);
		GiKbBuffSecGrpIncPKey pkey = (GiKbBuffSecGrpIncPKey)(schema.getGiKbBuffFactory().getFactorySecGrpInc().newPKey());
		pkey = (GiKbBuffSecGrpIncPKey)Buff.getPKey();
		GiKbBuffSecGrpInc existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateSecGrpInc",
				"Existing record not found",
				"Existing record not found",
				"SecGrpInc",
				"SecGrpInc",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateSecGrpInc",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffSecGrpIncByClusterIdxKey existingKeyClusterIdx = (GiKbBuffSecGrpIncByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByClusterIdxKey();
		existingKeyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffSecGrpIncByClusterIdxKey newKeyClusterIdx = (GiKbBuffSecGrpIncByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByClusterIdxKey();
		newKeyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffSecGrpIncByGroupIdxKey existingKeyGroupIdx = (GiKbBuffSecGrpIncByGroupIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByGroupIdxKey();
		existingKeyGroupIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyGroupIdx.setRequiredSecGroupId( existing.getRequiredSecGroupId() );

		GiKbBuffSecGrpIncByGroupIdxKey newKeyGroupIdx = (GiKbBuffSecGrpIncByGroupIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByGroupIdxKey();
		newKeyGroupIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyGroupIdx.setRequiredSecGroupId( Buff.getRequiredSecGroupId() );

		GiKbBuffSecGrpIncByIncludeIdxKey existingKeyIncludeIdx = (GiKbBuffSecGrpIncByIncludeIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByIncludeIdxKey();
		existingKeyIncludeIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyIncludeIdx.setRequiredIncludeGroupId( existing.getRequiredIncludeGroupId() );

		GiKbBuffSecGrpIncByIncludeIdxKey newKeyIncludeIdx = (GiKbBuffSecGrpIncByIncludeIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByIncludeIdxKey();
		newKeyIncludeIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyIncludeIdx.setRequiredIncludeGroupId( Buff.getRequiredIncludeGroupId() );

		GiKbBuffSecGrpIncByUIncludeIdxKey existingKeyUIncludeIdx = (GiKbBuffSecGrpIncByUIncludeIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByUIncludeIdxKey();
		existingKeyUIncludeIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyUIncludeIdx.setRequiredSecGroupId( existing.getRequiredSecGroupId() );
		existingKeyUIncludeIdx.setRequiredIncludeGroupId( existing.getRequiredIncludeGroupId() );

		GiKbBuffSecGrpIncByUIncludeIdxKey newKeyUIncludeIdx = (GiKbBuffSecGrpIncByUIncludeIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByUIncludeIdxKey();
		newKeyUIncludeIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyUIncludeIdx.setRequiredSecGroupId( Buff.getRequiredSecGroupId() );
		newKeyUIncludeIdx.setRequiredIncludeGroupId( Buff.getRequiredIncludeGroupId() );

		// Check unique indexes

		if( ! existingKeyUIncludeIdx.equals( newKeyUIncludeIdx ) ) {
			if( dictByUIncludeIdx.containsKey( newKeyUIncludeIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateSecGrpInc",
					"SecGrpIncUIncludeIdx",
					"SecGrpIncUIncludeIdx",
					newKeyUIncludeIdx );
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
						"updateSecGrpInc",
						"Owner",
						"Owner",
						"SecGrpIncCluster",
						"SecGrpIncCluster",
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
						"updateSecGrpInc",
						"Container",
						"Container",
						"SecGrpIncGroup",
						"SecGrpIncGroup",
						"SecGroup",
						"SecGroup",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc > subdict;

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
			subdict = new HashMap< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc >();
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
			subdict = new HashMap< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc >();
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
			subdict = new HashMap< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc >();
			dictByIncludeIdx.put( newKeyIncludeIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUIncludeIdx.remove( existingKeyUIncludeIdx );
		dictByUIncludeIdx.put( newKeyUIncludeIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteSecGrpInc( IGiKbAuthorization Authorization,
		IGiKbSecGrpInc iBuff )
	{
		final String S_ProcName = "GiKbRamSecGrpIncTable.deleteSecGrpInc() ";
		GiKbBuffSecGrpInc Buff = (GiKbBuffSecGrpInc)ensureRec(iBuff);
		int classCode;
		GiKbBuffSecGrpIncPKey pkey = (GiKbBuffSecGrpIncPKey)(Buff.getPKey());
		GiKbBuffSecGrpInc existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSecGrpInc",
				pkey );
		}
		GiKbBuffSecGrpIncByClusterIdxKey keyClusterIdx = (GiKbBuffSecGrpIncByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffSecGrpIncByGroupIdxKey keyGroupIdx = (GiKbBuffSecGrpIncByGroupIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByGroupIdxKey();
		keyGroupIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyGroupIdx.setRequiredSecGroupId( existing.getRequiredSecGroupId() );

		GiKbBuffSecGrpIncByIncludeIdxKey keyIncludeIdx = (GiKbBuffSecGrpIncByIncludeIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByIncludeIdxKey();
		keyIncludeIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyIncludeIdx.setRequiredIncludeGroupId( existing.getRequiredIncludeGroupId() );

		GiKbBuffSecGrpIncByUIncludeIdxKey keyUIncludeIdx = (GiKbBuffSecGrpIncByUIncludeIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByUIncludeIdxKey();
		keyUIncludeIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUIncludeIdx.setRequiredSecGroupId( existing.getRequiredSecGroupId() );
		keyUIncludeIdx.setRequiredIncludeGroupId( existing.getRequiredIncludeGroupId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffSecGrpIncPKey, GiKbBuffSecGrpInc > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByClusterIdx.get( keyClusterIdx );
		subdict.remove( pkey );

		subdict = dictByGroupIdx.get( keyGroupIdx );
		subdict.remove( pkey );

		subdict = dictByIncludeIdx.get( keyIncludeIdx );
		subdict.remove( pkey );

		dictByUIncludeIdx.remove( keyUIncludeIdx );

	}
	@Override
	public void deleteSecGrpIncByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		long SecGrpIncId )
	{
		GiKbBuffSecGrpIncPKey key = (GiKbBuffSecGrpIncPKey)(schema.getGiKbBuffFactory().getFactorySecGrpInc().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGrpIncId( SecGrpIncId );
		deleteSecGrpIncByIdIdx( Authorization, key );
	}

	@Override
	public void deleteSecGrpIncByIdIdx( IGiKbAuthorization Authorization,
		IGiKbSecGrpIncPKey PKey )
	{
		GiKbBuffSecGrpIncPKey key = (GiKbBuffSecGrpIncPKey)(schema.getGiKbBuffFactory().getFactorySecGrpInc().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecGrpIncId( PKey.getRequiredSecGrpIncId() );
		GiKbBuffSecGrpIncPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffSecGrpInc cur;
		LinkedList<GiKbBuffSecGrpInc> matchSet = new LinkedList<GiKbBuffSecGrpInc>();
		Iterator<GiKbBuffSecGrpInc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGrpInc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGrpInc)(schema.getTableSecGrpInc().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGrpIncId() ));
			deleteSecGrpInc( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGrpIncByClusterIdx( IGiKbAuthorization Authorization,
		long argClusterId )
	{
		GiKbBuffSecGrpIncByClusterIdxKey key = (GiKbBuffSecGrpIncByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByClusterIdxKey();
		key.setRequiredClusterId( argClusterId );
		deleteSecGrpIncByClusterIdx( Authorization, key );
	}

	@Override
	public void deleteSecGrpIncByClusterIdx( IGiKbAuthorization Authorization,
		IGiKbSecGrpIncByClusterIdxKey argKey )
	{
		GiKbBuffSecGrpInc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGrpInc> matchSet = new LinkedList<GiKbBuffSecGrpInc>();
		Iterator<GiKbBuffSecGrpInc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGrpInc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGrpInc)(schema.getTableSecGrpInc().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGrpIncId() ));
			deleteSecGrpInc( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGrpIncByGroupIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecGroupId )
	{
		GiKbBuffSecGrpIncByGroupIdxKey key = (GiKbBuffSecGrpIncByGroupIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByGroupIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredSecGroupId( argSecGroupId );
		deleteSecGrpIncByGroupIdx( Authorization, key );
	}

	@Override
	public void deleteSecGrpIncByGroupIdx( IGiKbAuthorization Authorization,
		IGiKbSecGrpIncByGroupIdxKey argKey )
	{
		GiKbBuffSecGrpInc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGrpInc> matchSet = new LinkedList<GiKbBuffSecGrpInc>();
		Iterator<GiKbBuffSecGrpInc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGrpInc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGrpInc)(schema.getTableSecGrpInc().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGrpIncId() ));
			deleteSecGrpInc( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGrpIncByIncludeIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argIncludeGroupId )
	{
		GiKbBuffSecGrpIncByIncludeIdxKey key = (GiKbBuffSecGrpIncByIncludeIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByIncludeIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredIncludeGroupId( argIncludeGroupId );
		deleteSecGrpIncByIncludeIdx( Authorization, key );
	}

	@Override
	public void deleteSecGrpIncByIncludeIdx( IGiKbAuthorization Authorization,
		IGiKbSecGrpIncByIncludeIdxKey argKey )
	{
		GiKbBuffSecGrpInc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGrpInc> matchSet = new LinkedList<GiKbBuffSecGrpInc>();
		Iterator<GiKbBuffSecGrpInc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGrpInc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGrpInc)(schema.getTableSecGrpInc().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGrpIncId() ));
			deleteSecGrpInc( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGrpIncByUIncludeIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecGroupId,
		int argIncludeGroupId )
	{
		GiKbBuffSecGrpIncByUIncludeIdxKey key = (GiKbBuffSecGrpIncByUIncludeIdxKey)schema.getGiKbBuffFactory().getFactorySecGrpInc().newByUIncludeIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredSecGroupId( argSecGroupId );
		key.setRequiredIncludeGroupId( argIncludeGroupId );
		deleteSecGrpIncByUIncludeIdx( Authorization, key );
	}

	@Override
	public void deleteSecGrpIncByUIncludeIdx( IGiKbAuthorization Authorization,
		IGiKbSecGrpIncByUIncludeIdxKey argKey )
	{
		GiKbBuffSecGrpInc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGrpInc> matchSet = new LinkedList<GiKbBuffSecGrpInc>();
		Iterator<GiKbBuffSecGrpInc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGrpInc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGrpInc)(schema.getTableSecGrpInc().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGrpIncId() ));
			deleteSecGrpInc( Authorization, cur );
		}
	}
}
