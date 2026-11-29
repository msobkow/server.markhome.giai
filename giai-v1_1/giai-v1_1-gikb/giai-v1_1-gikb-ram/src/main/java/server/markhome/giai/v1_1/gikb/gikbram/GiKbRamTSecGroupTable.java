
// Description: Java 25 in-memory RAM DbIO implementation for TSecGroup.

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
 *	GiKbRamTSecGroupTable in-memory RAM DbIO implementation
 *	for TSecGroup.
 */
public class GiKbRamTSecGroupTable
	implements IGiKbTSecGroupTable
{
	private IGiKbSchema schema;
	private Map< IGiKbTSecGroupPKey,
				GiKbBuffTSecGroup > dictByPKey
		= new HashMap< IGiKbTSecGroupPKey,
				GiKbBuffTSecGroup >();
	private Map< GiKbBuffTSecGroupByTenantIdxKey,
				Map< GiKbBuffTSecGroupPKey,
					GiKbBuffTSecGroup >> dictByTenantIdx
		= new HashMap< GiKbBuffTSecGroupByTenantIdxKey,
				Map< GiKbBuffTSecGroupPKey,
					GiKbBuffTSecGroup >>();
	private Map< GiKbBuffTSecGroupByTenantVisIdxKey,
				Map< GiKbBuffTSecGroupPKey,
					GiKbBuffTSecGroup >> dictByTenantVisIdx
		= new HashMap< GiKbBuffTSecGroupByTenantVisIdxKey,
				Map< GiKbBuffTSecGroupPKey,
					GiKbBuffTSecGroup >>();
	private Map< GiKbBuffTSecGroupByUNameIdxKey,
			GiKbBuffTSecGroup > dictByUNameIdx
		= new HashMap< GiKbBuffTSecGroupByUNameIdxKey,
			GiKbBuffTSecGroup >();

	public GiKbRamTSecGroupTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffTSecGroup ensureRec(IGiKbTSecGroup rec) {
		return (((GiKbBuffTSecGroupFactoryService)(schema.getGiKbBuffFactory().getFactoryTSecGroup())).ensureRec(rec));
	}

	@Override
	public IGiKbTSecGroup createTSecGroup( IGiKbAuthorization Authorization,
		IGiKbTSecGroup iBuff )
	{
		final String S_ProcName = "createTSecGroup";
		
		GiKbBuffTSecGroup Buff = (GiKbBuffTSecGroup)ensureRec(iBuff);
		GiKbBuffTSecGroupPKey pkey = (GiKbBuffTSecGroupPKey)(schema.getGiKbBuffFactory().getFactoryTSecGroup().newPKey());
		pkey.setRequiredTenantId(Buff.getRequiredTenantId());
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredTSecGroupId( schema.nextTSecGroupIdGen() );
		Buff.setRequiredContainerTenant( pkey.getRequiredTenantId() );
		Buff.setRequiredTenantId( pkey.getRequiredTenantId() );
		Buff.setRequiredTSecGroupId( pkey.getRequiredTSecGroupId() );
		GiKbBuffTSecGroupByTenantIdxKey keyTenantIdx = (GiKbBuffTSecGroupByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGroup().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		GiKbBuffTSecGroupByTenantVisIdxKey keyTenantVisIdx = (GiKbBuffTSecGroupByTenantVisIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGroup().newByTenantVisIdxKey();
		keyTenantVisIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyTenantVisIdx.setRequiredIsVisible( Buff.getRequiredIsVisible() );

		GiKbBuffTSecGroupByUNameIdxKey keyUNameIdx = (GiKbBuffTSecGroupByUNameIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGroup().newByUNameIdxKey();
		keyUNameIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"TSecGroupUNameIdx",
				"TSecGroupUNameIdx",
				keyUNameIdx );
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
						"Container",
						"Container",
						"TSecGroupTenant",
						"TSecGroupTenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffTSecGroupPKey, GiKbBuffTSecGroup > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< GiKbBuffTSecGroupPKey, GiKbBuffTSecGroup >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		Map< GiKbBuffTSecGroupPKey, GiKbBuffTSecGroup > subdictTenantVisIdx;
		if( dictByTenantVisIdx.containsKey( keyTenantVisIdx ) ) {
			subdictTenantVisIdx = dictByTenantVisIdx.get( keyTenantVisIdx );
		}
		else {
			subdictTenantVisIdx = new HashMap< GiKbBuffTSecGroupPKey, GiKbBuffTSecGroup >();
			dictByTenantVisIdx.put( keyTenantVisIdx, subdictTenantVisIdx );
		}
		subdictTenantVisIdx.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbTSecGroup.CLASS_CODE) {
				GiKbBuffTSecGroup retbuff = ((GiKbBuffTSecGroup)(schema.getGiKbBuffFactory().getFactoryTSecGroup().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbTSecGroup readDerived( IGiKbAuthorization Authorization,
		long TenantId,
		int TSecGroupId )
	{
		{	$implCommaIJavaOptAtomType$ testTenantId = TenantId;
			if (testTenantId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testTSecGroupId = TSecGroupId;
			if (testTSecGroupId == null) {
				return( null );
			}
		}
		GiKbBuffTSecGroupPKey key = (GiKbBuffTSecGroupPKey)(schema.getGiKbBuffFactory().getFactoryTSecGroup().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbTSecGroup readDerived( IGiKbAuthorization Authorization,
		IGiKbTSecGroupPKey PKey )
	{
		final String S_ProcName = "GiKbRamTSecGroup.readDerived";
		GiKbBuffTSecGroupPKey key = (GiKbBuffTSecGroupPKey)(schema.getGiKbBuffFactory().getFactoryTSecGroup().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredTSecGroupId( PKey.getRequiredTSecGroupId() );
		IGiKbTSecGroup buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTSecGroup lockDerived( IGiKbAuthorization Authorization,
		IGiKbTSecGroupPKey PKey )
	{
		final String S_ProcName = "GiKbRamTSecGroup.lockDerived";
		GiKbBuffTSecGroupPKey key = (GiKbBuffTSecGroupPKey)(schema.getGiKbBuffFactory().getFactoryTSecGroup().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredTSecGroupId( PKey.getRequiredTSecGroupId() );
		IGiKbTSecGroup buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTSecGroup[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamTSecGroup.readAllDerived";
		IGiKbTSecGroup[] retList = new IGiKbTSecGroup[ dictByPKey.values().size() ];
		Iterator< GiKbBuffTSecGroup > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbTSecGroup[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamTSecGroup.readDerivedByTenantIdx";
		GiKbBuffTSecGroupByTenantIdxKey key = (GiKbBuffTSecGroupByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGroup().newByTenantIdxKey();

		key.setRequiredTenantId( TenantId );
		IGiKbTSecGroup[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< GiKbBuffTSecGroupPKey, GiKbBuffTSecGroup > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new IGiKbTSecGroup[ subdictTenantIdx.size() ];
			Iterator< GiKbBuffTSecGroup > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffTSecGroupPKey, GiKbBuffTSecGroup > subdictTenantIdx
				= new HashMap< GiKbBuffTSecGroupPKey, GiKbBuffTSecGroup >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new IGiKbTSecGroup[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbTSecGroup[] readDerivedByTenantVisIdx( IGiKbAuthorization Authorization,
		long TenantId,
		boolean IsVisible )
	{
		final String S_ProcName = "GiKbRamTSecGroup.readDerivedByTenantVisIdx";
		GiKbBuffTSecGroupByTenantVisIdxKey key = (GiKbBuffTSecGroupByTenantVisIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGroup().newByTenantVisIdxKey();

		key.setRequiredTenantId( TenantId );
		key.setRequiredIsVisible( IsVisible );
		IGiKbTSecGroup[] recArray;
		if( dictByTenantVisIdx.containsKey( key ) ) {
			Map< GiKbBuffTSecGroupPKey, GiKbBuffTSecGroup > subdictTenantVisIdx
				= dictByTenantVisIdx.get( key );
			recArray = new IGiKbTSecGroup[ subdictTenantVisIdx.size() ];
			Iterator< GiKbBuffTSecGroup > iter = subdictTenantVisIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffTSecGroupPKey, GiKbBuffTSecGroup > subdictTenantVisIdx
				= new HashMap< GiKbBuffTSecGroupPKey, GiKbBuffTSecGroup >();
			dictByTenantVisIdx.put( key, subdictTenantVisIdx );
			recArray = new IGiKbTSecGroup[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbTSecGroup readDerivedByUNameIdx( IGiKbAuthorization Authorization,
		long TenantId,
		String Name )
	{
		final String S_ProcName = "GiKbRamTSecGroup.readDerivedByUNameIdx";
		GiKbBuffTSecGroupByUNameIdxKey key = (GiKbBuffTSecGroupByUNameIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGroup().newByUNameIdxKey();

		key.setRequiredTenantId( TenantId );
		key.setRequiredName( Name );
		IGiKbTSecGroup buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTSecGroup readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		int TSecGroupId )
	{
		final String S_ProcName = "GiKbRamTSecGroup.readDerivedByIdIdx() ";
		GiKbBuffTSecGroupPKey key = (GiKbBuffTSecGroupPKey)(schema.getGiKbBuffFactory().getFactoryTSecGroup().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		IGiKbTSecGroup buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTSecGroup readRec( IGiKbAuthorization Authorization,
		long TenantId,
		int TSecGroupId )
	{
		GiKbBuffTSecGroupPKey key = (GiKbBuffTSecGroupPKey)(schema.getGiKbBuffFactory().getFactoryTSecGroup().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbTSecGroup readRec( IGiKbAuthorization Authorization,
		IGiKbTSecGroupPKey PKey )
	{
		final String S_ProcName = "GiKbRamTSecGroup.readRec";
		IGiKbTSecGroup buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbTSecGroup.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTSecGroup lockRec( IGiKbAuthorization Authorization,
		IGiKbTSecGroupPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbTSecGroup buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbTSecGroup.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTSecGroup[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamTSecGroup.readAllRec";
		IGiKbTSecGroup buff;
		ArrayList<IGiKbTSecGroup> filteredList = new ArrayList<IGiKbTSecGroup>();
		IGiKbTSecGroup[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbTSecGroup.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbTSecGroup[0] ) );
	}

	@Override
	public IGiKbTSecGroup readRecByIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		int TSecGroupId )
	{
		final String S_ProcName = "GiKbRamTSecGroup.readRecByIdIdx() ";
		IGiKbTSecGroup buff = readDerivedByIdIdx( Authorization,
			TenantId,
			TSecGroupId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbTSecGroup.CLASS_CODE ) ) {
			return( (IGiKbTSecGroup)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbTSecGroup[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamTSecGroup.readRecByTenantIdx() ";
		IGiKbTSecGroup buff;
		ArrayList<IGiKbTSecGroup> filteredList = new ArrayList<IGiKbTSecGroup>();
		IGiKbTSecGroup[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbTSecGroup.CLASS_CODE ) ) {
				filteredList.add( (IGiKbTSecGroup)buff );
			}
		}
		return( filteredList.toArray( new IGiKbTSecGroup[0] ) );
	}

	@Override
	public IGiKbTSecGroup[] readRecByTenantVisIdx( IGiKbAuthorization Authorization,
		long TenantId,
		boolean IsVisible )
	{
		final String S_ProcName = "GiKbRamTSecGroup.readRecByTenantVisIdx() ";
		IGiKbTSecGroup buff;
		ArrayList<IGiKbTSecGroup> filteredList = new ArrayList<IGiKbTSecGroup>();
		IGiKbTSecGroup[] buffList = readDerivedByTenantVisIdx( Authorization,
			TenantId,
			IsVisible );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbTSecGroup.CLASS_CODE ) ) {
				filteredList.add( (IGiKbTSecGroup)buff );
			}
		}
		return( filteredList.toArray( new IGiKbTSecGroup[0] ) );
	}

	@Override
	public IGiKbTSecGroup readRecByUNameIdx( IGiKbAuthorization Authorization,
		long TenantId,
		String Name )
	{
		final String S_ProcName = "GiKbRamTSecGroup.readRecByUNameIdx() ";
		IGiKbTSecGroup buff = readDerivedByUNameIdx( Authorization,
			TenantId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbTSecGroup.CLASS_CODE ) ) {
			return( (IGiKbTSecGroup)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbTSecGroup updateTSecGroup( IGiKbAuthorization Authorization,
		IGiKbTSecGroup iBuff )
	{
		GiKbBuffTSecGroup Buff = (GiKbBuffTSecGroup)ensureRec(iBuff);
		GiKbBuffTSecGroupPKey pkey = (GiKbBuffTSecGroupPKey)(schema.getGiKbBuffFactory().getFactoryTSecGroup().newPKey());
		pkey = (GiKbBuffTSecGroupPKey)Buff.getPKey();
		GiKbBuffTSecGroup existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateTSecGroup",
				"Existing record not found",
				"Existing record not found",
				"TSecGroup",
				"TSecGroup",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateTSecGroup",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffTSecGroupByTenantIdxKey existingKeyTenantIdx = (GiKbBuffTSecGroupByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGroup().newByTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		GiKbBuffTSecGroupByTenantIdxKey newKeyTenantIdx = (GiKbBuffTSecGroupByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGroup().newByTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		GiKbBuffTSecGroupByTenantVisIdxKey existingKeyTenantVisIdx = (GiKbBuffTSecGroupByTenantVisIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGroup().newByTenantVisIdxKey();
		existingKeyTenantVisIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyTenantVisIdx.setRequiredIsVisible( existing.getRequiredIsVisible() );

		GiKbBuffTSecGroupByTenantVisIdxKey newKeyTenantVisIdx = (GiKbBuffTSecGroupByTenantVisIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGroup().newByTenantVisIdxKey();
		newKeyTenantVisIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyTenantVisIdx.setRequiredIsVisible( Buff.getRequiredIsVisible() );

		GiKbBuffTSecGroupByUNameIdxKey existingKeyUNameIdx = (GiKbBuffTSecGroupByUNameIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGroup().newByUNameIdxKey();
		existingKeyUNameIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyUNameIdx.setRequiredName( existing.getRequiredName() );

		GiKbBuffTSecGroupByUNameIdxKey newKeyUNameIdx = (GiKbBuffTSecGroupByUNameIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGroup().newByUNameIdxKey();
		newKeyUNameIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateTSecGroup",
					"TSecGroupUNameIdx",
					"TSecGroupUNameIdx",
					newKeyUNameIdx );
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
						"updateTSecGroup",
						"Container",
						"Container",
						"TSecGroupTenant",
						"TSecGroupTenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffTSecGroupPKey, GiKbBuffTSecGroup > subdict;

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
			subdict = new HashMap< GiKbBuffTSecGroupPKey, GiKbBuffTSecGroup >();
			dictByTenantIdx.put( newKeyTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByTenantVisIdx.get( existingKeyTenantVisIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTenantVisIdx.containsKey( newKeyTenantVisIdx ) ) {
			subdict = dictByTenantVisIdx.get( newKeyTenantVisIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffTSecGroupPKey, GiKbBuffTSecGroup >();
			dictByTenantVisIdx.put( newKeyTenantVisIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteTSecGroup( IGiKbAuthorization Authorization,
		IGiKbTSecGroup iBuff )
	{
		final String S_ProcName = "GiKbRamTSecGroupTable.deleteTSecGroup() ";
		GiKbBuffTSecGroup Buff = (GiKbBuffTSecGroup)ensureRec(iBuff);
		int classCode;
		GiKbBuffTSecGroupPKey pkey = (GiKbBuffTSecGroupPKey)(Buff.getPKey());
		GiKbBuffTSecGroup existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteTSecGroup",
				pkey );
		}
					schema.getTableTSecGrpInc().deleteTSecGrpIncByIncludeIdx( Authorization,
						existing.getRequiredTenantId(),
						existing.getRequiredTSecGroupId() );
					schema.getTableTSecGrpMemb().deleteTSecGrpMembByGroupIdx( Authorization,
						existing.getRequiredTenantId(),
						existing.getRequiredTSecGroupId() );
					schema.getTableTSecGrpInc().deleteTSecGrpIncByGroupIdx( Authorization,
						existing.getRequiredTenantId(),
						existing.getRequiredTSecGroupId() );
		GiKbBuffTSecGroupByTenantIdxKey keyTenantIdx = (GiKbBuffTSecGroupByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGroup().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		GiKbBuffTSecGroupByTenantVisIdxKey keyTenantVisIdx = (GiKbBuffTSecGroupByTenantVisIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGroup().newByTenantVisIdxKey();
		keyTenantVisIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyTenantVisIdx.setRequiredIsVisible( existing.getRequiredIsVisible() );

		GiKbBuffTSecGroupByUNameIdxKey keyUNameIdx = (GiKbBuffTSecGroupByUNameIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGroup().newByUNameIdxKey();
		keyUNameIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffTSecGroupPKey, GiKbBuffTSecGroup > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		subdict = dictByTenantVisIdx.get( keyTenantVisIdx );
		subdict.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

	}
	@Override
	public void deleteTSecGroupByIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		int TSecGroupId )
	{
		GiKbBuffTSecGroupPKey key = (GiKbBuffTSecGroupPKey)(schema.getGiKbBuffFactory().getFactoryTSecGroup().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredTSecGroupId( TSecGroupId );
		deleteTSecGroupByIdIdx( Authorization, key );
	}

	@Override
	public void deleteTSecGroupByIdIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGroupPKey PKey )
	{
		GiKbBuffTSecGroupPKey key = (GiKbBuffTSecGroupPKey)(schema.getGiKbBuffFactory().getFactoryTSecGroup().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredTSecGroupId( PKey.getRequiredTSecGroupId() );
		GiKbBuffTSecGroupPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffTSecGroup cur;
		LinkedList<GiKbBuffTSecGroup> matchSet = new LinkedList<GiKbBuffTSecGroup>();
		Iterator<GiKbBuffTSecGroup> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTSecGroup> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTSecGroup)(schema.getTableTSecGroup().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredTSecGroupId() ));
			deleteTSecGroup( Authorization, cur );
		}
	}

	@Override
	public void deleteTSecGroupByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffTSecGroupByTenantIdxKey key = (GiKbBuffTSecGroupByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGroup().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteTSecGroupByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteTSecGroupByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGroupByTenantIdxKey argKey )
	{
		GiKbBuffTSecGroup cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffTSecGroup> matchSet = new LinkedList<GiKbBuffTSecGroup>();
		Iterator<GiKbBuffTSecGroup> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTSecGroup> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTSecGroup)(schema.getTableTSecGroup().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredTSecGroupId() ));
			deleteTSecGroup( Authorization, cur );
		}
	}

	@Override
	public void deleteTSecGroupByTenantVisIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		boolean argIsVisible )
	{
		GiKbBuffTSecGroupByTenantVisIdxKey key = (GiKbBuffTSecGroupByTenantVisIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGroup().newByTenantVisIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredIsVisible( argIsVisible );
		deleteTSecGroupByTenantVisIdx( Authorization, key );
	}

	@Override
	public void deleteTSecGroupByTenantVisIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGroupByTenantVisIdxKey argKey )
	{
		GiKbBuffTSecGroup cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffTSecGroup> matchSet = new LinkedList<GiKbBuffTSecGroup>();
		Iterator<GiKbBuffTSecGroup> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTSecGroup> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTSecGroup)(schema.getTableTSecGroup().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredTSecGroupId() ));
			deleteTSecGroup( Authorization, cur );
		}
	}

	@Override
	public void deleteTSecGroupByUNameIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		String argName )
	{
		GiKbBuffTSecGroupByUNameIdxKey key = (GiKbBuffTSecGroupByUNameIdxKey)schema.getGiKbBuffFactory().getFactoryTSecGroup().newByUNameIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredName( argName );
		deleteTSecGroupByUNameIdx( Authorization, key );
	}

	@Override
	public void deleteTSecGroupByUNameIdx( IGiKbAuthorization Authorization,
		IGiKbTSecGroupByUNameIdxKey argKey )
	{
		GiKbBuffTSecGroup cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffTSecGroup> matchSet = new LinkedList<GiKbBuffTSecGroup>();
		Iterator<GiKbBuffTSecGroup> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTSecGroup> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTSecGroup)(schema.getTableTSecGroup().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredTSecGroupId() ));
			deleteTSecGroup( Authorization, cur );
		}
	}
}
