
// Description: Java 25 in-memory RAM DbIO implementation for GelSwitchLimb.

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
 *	GiKbRamGelSwitchLimbTable in-memory RAM DbIO implementation
 *	for GelSwitchLimb.
 */
public class GiKbRamGelSwitchLimbTable
	implements IGiKbGelSwitchLimbTable
{
	private IGiKbSchema schema;
	private Map< IGiKbGelSwitchLimbPKey,
				GiKbBuffGelSwitchLimb > dictByPKey
		= new HashMap< IGiKbGelSwitchLimbPKey,
				GiKbBuffGelSwitchLimb >();
	private Map< GiKbBuffGelSwitchLimbByTenantIdxKey,
				Map< GiKbBuffGelSwitchLimbPKey,
					GiKbBuffGelSwitchLimb >> dictByTenantIdx
		= new HashMap< GiKbBuffGelSwitchLimbByTenantIdxKey,
				Map< GiKbBuffGelSwitchLimbPKey,
					GiKbBuffGelSwitchLimb >>();
	private Map< GiKbBuffGelSwitchLimbBySwitchIdxKey,
				Map< GiKbBuffGelSwitchLimbPKey,
					GiKbBuffGelSwitchLimb >> dictBySwitchIdx
		= new HashMap< GiKbBuffGelSwitchLimbBySwitchIdxKey,
				Map< GiKbBuffGelSwitchLimbPKey,
					GiKbBuffGelSwitchLimb >>();

	public GiKbRamGelSwitchLimbTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffGelSwitchLimb ensureRec(IGiKbGelSwitchLimb rec) {
		return (((GiKbBuffGelSwitchLimbFactoryService)(schema.getGiKbBuffFactory().getFactoryGelSwitchLimb())).ensureRec(rec));
	}

	@Override
	public IGiKbGelSwitchLimb createGelSwitchLimb( IGiKbAuthorization Authorization,
		IGiKbGelSwitchLimb iBuff )
	{
		final String S_ProcName = "createGelSwitchLimb";
		
		GiKbBuffGelSwitchLimb Buff = (GiKbBuffGelSwitchLimb)ensureRec(iBuff);
		GiKbBuffGelSwitchLimbPKey pkey = (GiKbBuffGelSwitchLimbPKey)(schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newPKey());
		pkey.setRequiredTenantId(Buff.getRequiredTenantId());
		pkey.setRequiredGelCacheId(Buff.getRequiredGelCacheId());
		pkey.setRequiredGelInstId(Buff.getRequiredGelInstId());
		pkey.setRequiredTenantId(Buff.getRequiredTenantId());
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );
		pkey.setRequiredGelInstId( Buff.getRequiredGelInstId() );
		pkey.setRequiredLimbName( Buff.getRequiredLimbName() );
		Buff.setRequiredParentSwitch( pkey.getRequiredTenantId(),
			pkey.getRequiredGelCacheId(),
			pkey.getRequiredGelInstId() );
		Buff.setRequiredOwnerTenant( pkey.getRequiredTenantId() );
		Buff.setRequiredTenantId( pkey.getRequiredTenantId() );
		Buff.setRequiredGelCacheId( pkey.getRequiredGelCacheId() );
		Buff.setRequiredGelInstId( pkey.getRequiredGelInstId() );
		Buff.setRequiredLimbName( pkey.getRequiredLimbName() );
		GiKbBuffGelSwitchLimbByTenantIdxKey keyTenantIdx = (GiKbBuffGelSwitchLimbByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		GiKbBuffGelSwitchLimbBySwitchIdxKey keySwitchIdx = (GiKbBuffGelSwitchLimbBySwitchIdxKey)schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newBySwitchIdxKey();
		keySwitchIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keySwitchIdx.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );
		keySwitchIdx.setRequiredGelInstId( Buff.getRequiredGelInstId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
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
						"Tenant",
						"Tenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffGelSwitchLimbPKey, GiKbBuffGelSwitchLimb > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< GiKbBuffGelSwitchLimbPKey, GiKbBuffGelSwitchLimb >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		Map< GiKbBuffGelSwitchLimbPKey, GiKbBuffGelSwitchLimb > subdictSwitchIdx;
		if( dictBySwitchIdx.containsKey( keySwitchIdx ) ) {
			subdictSwitchIdx = dictBySwitchIdx.get( keySwitchIdx );
		}
		else {
			subdictSwitchIdx = new HashMap< GiKbBuffGelSwitchLimbPKey, GiKbBuffGelSwitchLimb >();
			dictBySwitchIdx.put( keySwitchIdx, subdictSwitchIdx );
		}
		subdictSwitchIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbGelSwitchLimb.CLASS_CODE) {
				GiKbBuffGelSwitchLimb retbuff = ((GiKbBuffGelSwitchLimb)(schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbGelSwitchLimb readDerived( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName )
	{
		{	$implCommaIJavaOptAtomType$ testTenantId = TenantId;
			if (testTenantId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testGelCacheId = GelCacheId;
			if (testGelCacheId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testGelInstId = GelInstId;
			if (testGelInstId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testLimbName = LimbName;
			if (testLimbName == null) {
				return( null );
			}
		}
		GiKbBuffGelSwitchLimbPKey key = (GiKbBuffGelSwitchLimbPKey)(schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		key.setRequiredLimbName( LimbName );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbGelSwitchLimb readDerived( IGiKbAuthorization Authorization,
		IGiKbGelSwitchLimbPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelSwitchLimb.readDerived";
		GiKbBuffGelSwitchLimbPKey key = (GiKbBuffGelSwitchLimbPKey)(schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		key.setRequiredLimbName( PKey.getRequiredLimbName() );
		IGiKbGelSwitchLimb buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelSwitchLimb lockDerived( IGiKbAuthorization Authorization,
		IGiKbGelSwitchLimbPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelSwitchLimb.lockDerived";
		GiKbBuffGelSwitchLimbPKey key = (GiKbBuffGelSwitchLimbPKey)(schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		key.setRequiredLimbName( PKey.getRequiredLimbName() );
		IGiKbGelSwitchLimb buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelSwitchLimb[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamGelSwitchLimb.readAllDerived";
		IGiKbGelSwitchLimb[] retList = new IGiKbGelSwitchLimb[ dictByPKey.values().size() ];
		Iterator< GiKbBuffGelSwitchLimb > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbGelSwitchLimb[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGelSwitchLimb.readDerivedByTenantIdx";
		GiKbBuffGelSwitchLimbByTenantIdxKey key = (GiKbBuffGelSwitchLimbByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newByTenantIdxKey();

		key.setRequiredTenantId( TenantId );
		IGiKbGelSwitchLimb[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< GiKbBuffGelSwitchLimbPKey, GiKbBuffGelSwitchLimb > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new IGiKbGelSwitchLimb[ subdictTenantIdx.size() ];
			Iterator< GiKbBuffGelSwitchLimb > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelSwitchLimbPKey, GiKbBuffGelSwitchLimb > subdictTenantIdx
				= new HashMap< GiKbBuffGelSwitchLimbPKey, GiKbBuffGelSwitchLimb >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new IGiKbGelSwitchLimb[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelSwitchLimb[] readDerivedBySwitchIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelSwitchLimb.readDerivedBySwitchIdx";
		GiKbBuffGelSwitchLimbBySwitchIdxKey key = (GiKbBuffGelSwitchLimbBySwitchIdxKey)schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newBySwitchIdxKey();

		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		IGiKbGelSwitchLimb[] recArray;
		if( dictBySwitchIdx.containsKey( key ) ) {
			Map< GiKbBuffGelSwitchLimbPKey, GiKbBuffGelSwitchLimb > subdictSwitchIdx
				= dictBySwitchIdx.get( key );
			recArray = new IGiKbGelSwitchLimb[ subdictSwitchIdx.size() ];
			Iterator< GiKbBuffGelSwitchLimb > iter = subdictSwitchIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelSwitchLimbPKey, GiKbBuffGelSwitchLimb > subdictSwitchIdx
				= new HashMap< GiKbBuffGelSwitchLimbPKey, GiKbBuffGelSwitchLimb >();
			dictBySwitchIdx.put( key, subdictSwitchIdx );
			recArray = new IGiKbGelSwitchLimb[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelSwitchLimb readDerivedByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName )
	{
		final String S_ProcName = "GiKbRamGelSwitchLimb.readDerivedByPIdx() ";
		GiKbBuffGelSwitchLimbPKey key = (GiKbBuffGelSwitchLimbPKey)(schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		key.setRequiredLimbName( LimbName );
		IGiKbGelSwitchLimb buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelSwitchLimb readRec( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName )
	{
		GiKbBuffGelSwitchLimbPKey key = (GiKbBuffGelSwitchLimbPKey)(schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		key.setRequiredLimbName( LimbName );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbGelSwitchLimb readRec( IGiKbAuthorization Authorization,
		IGiKbGelSwitchLimbPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelSwitchLimb.readRec";
		IGiKbGelSwitchLimb buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelSwitchLimb.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelSwitchLimb lockRec( IGiKbAuthorization Authorization,
		IGiKbGelSwitchLimbPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbGelSwitchLimb buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelSwitchLimb.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelSwitchLimb[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamGelSwitchLimb.readAllRec";
		IGiKbGelSwitchLimb buff;
		ArrayList<IGiKbGelSwitchLimb> filteredList = new ArrayList<IGiKbGelSwitchLimb>();
		IGiKbGelSwitchLimb[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelSwitchLimb.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSwitchLimb[0] ) );
	}

	@Override
	public IGiKbGelSwitchLimb readRecByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName )
	{
		final String S_ProcName = "GiKbRamGelSwitchLimb.readRecByPIdx() ";
		IGiKbGelSwitchLimb buff = readDerivedByPIdx( Authorization,
			TenantId,
			GelCacheId,
			GelInstId,
			LimbName );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelSwitchLimb.CLASS_CODE ) ) {
			return( (IGiKbGelSwitchLimb)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGelSwitchLimb[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGelSwitchLimb.readRecByTenantIdx() ";
		IGiKbGelSwitchLimb buff;
		ArrayList<IGiKbGelSwitchLimb> filteredList = new ArrayList<IGiKbGelSwitchLimb>();
		IGiKbGelSwitchLimb[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelSwitchLimb.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelSwitchLimb)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSwitchLimb[0] ) );
	}

	@Override
	public IGiKbGelSwitchLimb[] readRecBySwitchIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelSwitchLimb.readRecBySwitchIdx() ";
		IGiKbGelSwitchLimb buff;
		ArrayList<IGiKbGelSwitchLimb> filteredList = new ArrayList<IGiKbGelSwitchLimb>();
		IGiKbGelSwitchLimb[] buffList = readDerivedBySwitchIdx( Authorization,
			TenantId,
			GelCacheId,
			GelInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelSwitchLimb.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelSwitchLimb)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSwitchLimb[0] ) );
	}

	@Override
	public IGiKbGelSwitchLimb updateGelSwitchLimb( IGiKbAuthorization Authorization,
		IGiKbGelSwitchLimb iBuff )
	{
		GiKbBuffGelSwitchLimb Buff = (GiKbBuffGelSwitchLimb)ensureRec(iBuff);
		GiKbBuffGelSwitchLimbPKey pkey = (GiKbBuffGelSwitchLimbPKey)(schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newPKey());
		pkey = (GiKbBuffGelSwitchLimbPKey)Buff.getPKey();
		GiKbBuffGelSwitchLimb existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateGelSwitchLimb",
				"Existing record not found",
				"Existing record not found",
				"GelSwitchLimb",
				"GelSwitchLimb",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateGelSwitchLimb",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffGelSwitchLimbByTenantIdxKey existingKeyTenantIdx = (GiKbBuffGelSwitchLimbByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newByTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		GiKbBuffGelSwitchLimbByTenantIdxKey newKeyTenantIdx = (GiKbBuffGelSwitchLimbByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newByTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		GiKbBuffGelSwitchLimbBySwitchIdxKey existingKeySwitchIdx = (GiKbBuffGelSwitchLimbBySwitchIdxKey)schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newBySwitchIdxKey();
		existingKeySwitchIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeySwitchIdx.setRequiredGelCacheId( existing.getRequiredGelCacheId() );
		existingKeySwitchIdx.setRequiredGelInstId( existing.getRequiredGelInstId() );

		GiKbBuffGelSwitchLimbBySwitchIdxKey newKeySwitchIdx = (GiKbBuffGelSwitchLimbBySwitchIdxKey)schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newBySwitchIdxKey();
		newKeySwitchIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeySwitchIdx.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );
		newKeySwitchIdx.setRequiredGelInstId( Buff.getRequiredGelInstId() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateGelSwitchLimb",
						"Owner",
						"Owner",
						"Tenant",
						"Tenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffGelSwitchLimbPKey, GiKbBuffGelSwitchLimb > subdict;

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
			subdict = new HashMap< GiKbBuffGelSwitchLimbPKey, GiKbBuffGelSwitchLimb >();
			dictByTenantIdx.put( newKeyTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictBySwitchIdx.get( existingKeySwitchIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictBySwitchIdx.containsKey( newKeySwitchIdx ) ) {
			subdict = dictBySwitchIdx.get( newKeySwitchIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelSwitchLimbPKey, GiKbBuffGelSwitchLimb >();
			dictBySwitchIdx.put( newKeySwitchIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteGelSwitchLimb( IGiKbAuthorization Authorization,
		IGiKbGelSwitchLimb iBuff )
	{
		final String S_ProcName = "GiKbRamGelSwitchLimbTable.deleteGelSwitchLimb() ";
		GiKbBuffGelSwitchLimb Buff = (GiKbBuffGelSwitchLimb)ensureRec(iBuff);
		int classCode;
		GiKbBuffGelSwitchLimbPKey pkey = (GiKbBuffGelSwitchLimbPKey)(Buff.getPKey());
		GiKbBuffGelSwitchLimb existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteGelSwitchLimb",
				pkey );
		}
		GiKbBuffGelSwitchLimbByTenantIdxKey keyTenantIdx = (GiKbBuffGelSwitchLimbByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		GiKbBuffGelSwitchLimbBySwitchIdxKey keySwitchIdx = (GiKbBuffGelSwitchLimbBySwitchIdxKey)schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newBySwitchIdxKey();
		keySwitchIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keySwitchIdx.setRequiredGelCacheId( existing.getRequiredGelCacheId() );
		keySwitchIdx.setRequiredGelInstId( existing.getRequiredGelInstId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffGelSwitchLimbPKey, GiKbBuffGelSwitchLimb > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		subdict = dictBySwitchIdx.get( keySwitchIdx );
		subdict.remove( pkey );

	}
	@Override
	public void deleteGelSwitchLimbByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId,
		String LimbName )
	{
		GiKbBuffGelSwitchLimbPKey key = (GiKbBuffGelSwitchLimbPKey)(schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		key.setRequiredLimbName( LimbName );
		deleteGelSwitchLimbByPIdx( Authorization, key );
	}

	@Override
	public void deleteGelSwitchLimbByPIdx( IGiKbAuthorization Authorization,
		IGiKbGelSwitchLimbPKey PKey )
	{
		GiKbBuffGelSwitchLimbPKey key = (GiKbBuffGelSwitchLimbPKey)(schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		key.setRequiredLimbName( PKey.getRequiredLimbName() );
		GiKbBuffGelSwitchLimbPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffGelSwitchLimb cur;
		LinkedList<GiKbBuffGelSwitchLimb> matchSet = new LinkedList<GiKbBuffGelSwitchLimb>();
		Iterator<GiKbBuffGelSwitchLimb> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSwitchLimb> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSwitchLimb)(schema.getTableGelSwitchLimb().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId(),
				cur.getRequiredLimbName() ));
			deleteGelSwitchLimb( Authorization, cur );
		}
	}

	@Override
	public void deleteGelSwitchLimbByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffGelSwitchLimbByTenantIdxKey key = (GiKbBuffGelSwitchLimbByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGelSwitchLimbByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteGelSwitchLimbByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGelSwitchLimbByTenantIdxKey argKey )
	{
		GiKbBuffGelSwitchLimb cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelSwitchLimb> matchSet = new LinkedList<GiKbBuffGelSwitchLimb>();
		Iterator<GiKbBuffGelSwitchLimb> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSwitchLimb> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSwitchLimb)(schema.getTableGelSwitchLimb().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId(),
				cur.getRequiredLimbName() ));
			deleteGelSwitchLimb( Authorization, cur );
		}
	}

	@Override
	public void deleteGelSwitchLimbBySwitchIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId,
		long argGelInstId )
	{
		GiKbBuffGelSwitchLimbBySwitchIdxKey key = (GiKbBuffGelSwitchLimbBySwitchIdxKey)schema.getGiKbBuffFactory().getFactoryGelSwitchLimb().newBySwitchIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredGelCacheId( argGelCacheId );
		key.setRequiredGelInstId( argGelInstId );
		deleteGelSwitchLimbBySwitchIdx( Authorization, key );
	}

	@Override
	public void deleteGelSwitchLimbBySwitchIdx( IGiKbAuthorization Authorization,
		IGiKbGelSwitchLimbBySwitchIdxKey argKey )
	{
		GiKbBuffGelSwitchLimb cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelSwitchLimb> matchSet = new LinkedList<GiKbBuffGelSwitchLimb>();
		Iterator<GiKbBuffGelSwitchLimb> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSwitchLimb> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSwitchLimb)(schema.getTableGelSwitchLimb().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId(),
				cur.getRequiredLimbName() ));
			deleteGelSwitchLimb( Authorization, cur );
		}
	}
}
