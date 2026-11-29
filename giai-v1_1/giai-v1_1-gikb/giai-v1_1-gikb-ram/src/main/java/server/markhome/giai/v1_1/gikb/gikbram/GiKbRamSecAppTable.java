
// Description: Java 25 in-memory RAM DbIO implementation for SecApp.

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
 *	GiKbRamSecAppTable in-memory RAM DbIO implementation
 *	for SecApp.
 */
public class GiKbRamSecAppTable
	implements IGiKbSecAppTable
{
	private IGiKbSchema schema;
	private Map< IGiKbSecAppPKey,
				GiKbBuffSecApp > dictByPKey
		= new HashMap< IGiKbSecAppPKey,
				GiKbBuffSecApp >();
	private Map< GiKbBuffSecAppByClusterIdxKey,
				Map< GiKbBuffSecAppPKey,
					GiKbBuffSecApp >> dictByClusterIdx
		= new HashMap< GiKbBuffSecAppByClusterIdxKey,
				Map< GiKbBuffSecAppPKey,
					GiKbBuffSecApp >>();
	private Map< GiKbBuffSecAppByUJEEMountIdxKey,
			GiKbBuffSecApp > dictByUJEEMountIdx
		= new HashMap< GiKbBuffSecAppByUJEEMountIdxKey,
			GiKbBuffSecApp >();

	public GiKbRamSecAppTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffSecApp ensureRec(IGiKbSecApp rec) {
		return (((GiKbBuffSecAppFactoryService)(schema.getGiKbBuffFactory().getFactorySecApp())).ensureRec(rec));
	}

	@Override
	public IGiKbSecApp createSecApp( IGiKbAuthorization Authorization,
		IGiKbSecApp iBuff )
	{
		final String S_ProcName = "createSecApp";
		
		GiKbBuffSecApp Buff = (GiKbBuffSecApp)ensureRec(iBuff);
		GiKbBuffSecAppPKey pkey = (GiKbBuffSecAppPKey)(schema.getGiKbBuffFactory().getFactorySecApp().newPKey());
		pkey.setRequiredClusterId(Buff.getRequiredClusterId());
		pkey.setRequiredClusterId( Buff.getRequiredClusterId() );
		pkey.setRequiredSecAppId( schema.nextSecAppIdGen() );
		Buff.setRequiredContainerCluster( pkey.getRequiredClusterId() );
		Buff.setRequiredClusterId( pkey.getRequiredClusterId() );
		Buff.setRequiredSecAppId( pkey.getRequiredSecAppId() );
		GiKbBuffSecAppByClusterIdxKey keyClusterIdx = (GiKbBuffSecAppByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffSecAppByUJEEMountIdxKey keyUJEEMountIdx = (GiKbBuffSecAppByUJEEMountIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByUJEEMountIdxKey();
		keyUJEEMountIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyUJEEMountIdx.setRequiredJEEMountName( Buff.getRequiredJEEMountName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUJEEMountIdx.containsKey( keyUJEEMountIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"SecAppUJEEMountIdx",
				"SecAppUJEEMountIdx",
				keyUJEEMountIdx );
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
						"Container",
						"Container",
						"SecAppCluster",
						"SecAppCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffSecAppPKey, GiKbBuffSecApp > subdictClusterIdx;
		if( dictByClusterIdx.containsKey( keyClusterIdx ) ) {
			subdictClusterIdx = dictByClusterIdx.get( keyClusterIdx );
		}
		else {
			subdictClusterIdx = new HashMap< GiKbBuffSecAppPKey, GiKbBuffSecApp >();
			dictByClusterIdx.put( keyClusterIdx, subdictClusterIdx );
		}
		subdictClusterIdx.put( pkey, Buff );

		dictByUJEEMountIdx.put( keyUJEEMountIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbSecApp.CLASS_CODE) {
				GiKbBuffSecApp retbuff = ((GiKbBuffSecApp)(schema.getGiKbBuffFactory().getFactorySecApp().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbSecApp readDerived( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecAppId )
	{
		{	$implCommaIJavaOptAtomType$ testClusterId = ClusterId;
			if (testClusterId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testSecAppId = SecAppId;
			if (testSecAppId == null) {
				return( null );
			}
		}
		GiKbBuffSecAppPKey key = (GiKbBuffSecAppPKey)(schema.getGiKbBuffFactory().getFactorySecApp().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbSecApp readDerived( IGiKbAuthorization Authorization,
		IGiKbSecAppPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecApp.readDerived";
		GiKbBuffSecAppPKey key = (GiKbBuffSecAppPKey)(schema.getGiKbBuffFactory().getFactorySecApp().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecAppId( PKey.getRequiredSecAppId() );
		IGiKbSecApp buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecApp lockDerived( IGiKbAuthorization Authorization,
		IGiKbSecAppPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecApp.lockDerived";
		GiKbBuffSecAppPKey key = (GiKbBuffSecAppPKey)(schema.getGiKbBuffFactory().getFactorySecApp().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecAppId( PKey.getRequiredSecAppId() );
		IGiKbSecApp buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecApp[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamSecApp.readAllDerived";
		IGiKbSecApp[] retList = new IGiKbSecApp[ dictByPKey.values().size() ];
		Iterator< GiKbBuffSecApp > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbSecApp[] readDerivedByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamSecApp.readDerivedByClusterIdx";
		GiKbBuffSecAppByClusterIdxKey key = (GiKbBuffSecAppByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByClusterIdxKey();

		key.setRequiredClusterId( ClusterId );
		IGiKbSecApp[] recArray;
		if( dictByClusterIdx.containsKey( key ) ) {
			Map< GiKbBuffSecAppPKey, GiKbBuffSecApp > subdictClusterIdx
				= dictByClusterIdx.get( key );
			recArray = new IGiKbSecApp[ subdictClusterIdx.size() ];
			Iterator< GiKbBuffSecApp > iter = subdictClusterIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecAppPKey, GiKbBuffSecApp > subdictClusterIdx
				= new HashMap< GiKbBuffSecAppPKey, GiKbBuffSecApp >();
			dictByClusterIdx.put( key, subdictClusterIdx );
			recArray = new IGiKbSecApp[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecApp readDerivedByUJEEMountIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		String JEEMountName )
	{
		final String S_ProcName = "GiKbRamSecApp.readDerivedByUJEEMountIdx";
		GiKbBuffSecAppByUJEEMountIdxKey key = (GiKbBuffSecAppByUJEEMountIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByUJEEMountIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredJEEMountName( JEEMountName );
		IGiKbSecApp buff;
		if( dictByUJEEMountIdx.containsKey( key ) ) {
			buff = dictByUJEEMountIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecApp readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecAppId )
	{
		final String S_ProcName = "GiKbRamSecApp.readDerivedByIdIdx() ";
		GiKbBuffSecAppPKey key = (GiKbBuffSecAppPKey)(schema.getGiKbBuffFactory().getFactorySecApp().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		IGiKbSecApp buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecApp readRec( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecAppId )
	{
		GiKbBuffSecAppPKey key = (GiKbBuffSecAppPKey)(schema.getGiKbBuffFactory().getFactorySecApp().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbSecApp readRec( IGiKbAuthorization Authorization,
		IGiKbSecAppPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecApp.readRec";
		IGiKbSecApp buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecApp.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecApp lockRec( IGiKbAuthorization Authorization,
		IGiKbSecAppPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbSecApp buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecApp.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecApp[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamSecApp.readAllRec";
		IGiKbSecApp buff;
		ArrayList<IGiKbSecApp> filteredList = new ArrayList<IGiKbSecApp>();
		IGiKbSecApp[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecApp.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecApp[0] ) );
	}

	@Override
	public IGiKbSecApp readRecByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecAppId )
	{
		final String S_ProcName = "GiKbRamSecApp.readRecByIdIdx() ";
		IGiKbSecApp buff = readDerivedByIdIdx( Authorization,
			ClusterId,
			SecAppId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecApp.CLASS_CODE ) ) {
			return( (IGiKbSecApp)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecApp[] readRecByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamSecApp.readRecByClusterIdx() ";
		IGiKbSecApp buff;
		ArrayList<IGiKbSecApp> filteredList = new ArrayList<IGiKbSecApp>();
		IGiKbSecApp[] buffList = readDerivedByClusterIdx( Authorization,
			ClusterId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecApp.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecApp)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecApp[0] ) );
	}

	@Override
	public IGiKbSecApp readRecByUJEEMountIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		String JEEMountName )
	{
		final String S_ProcName = "GiKbRamSecApp.readRecByUJEEMountIdx() ";
		IGiKbSecApp buff = readDerivedByUJEEMountIdx( Authorization,
			ClusterId,
			JEEMountName );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecApp.CLASS_CODE ) ) {
			return( (IGiKbSecApp)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecApp updateSecApp( IGiKbAuthorization Authorization,
		IGiKbSecApp iBuff )
	{
		GiKbBuffSecApp Buff = (GiKbBuffSecApp)ensureRec(iBuff);
		GiKbBuffSecAppPKey pkey = (GiKbBuffSecAppPKey)(schema.getGiKbBuffFactory().getFactorySecApp().newPKey());
		pkey = (GiKbBuffSecAppPKey)Buff.getPKey();
		GiKbBuffSecApp existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateSecApp",
				"Existing record not found",
				"Existing record not found",
				"SecApp",
				"SecApp",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateSecApp",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffSecAppByClusterIdxKey existingKeyClusterIdx = (GiKbBuffSecAppByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByClusterIdxKey();
		existingKeyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffSecAppByClusterIdxKey newKeyClusterIdx = (GiKbBuffSecAppByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByClusterIdxKey();
		newKeyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffSecAppByUJEEMountIdxKey existingKeyUJEEMountIdx = (GiKbBuffSecAppByUJEEMountIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByUJEEMountIdxKey();
		existingKeyUJEEMountIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyUJEEMountIdx.setRequiredJEEMountName( existing.getRequiredJEEMountName() );

		GiKbBuffSecAppByUJEEMountIdxKey newKeyUJEEMountIdx = (GiKbBuffSecAppByUJEEMountIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByUJEEMountIdxKey();
		newKeyUJEEMountIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyUJEEMountIdx.setRequiredJEEMountName( Buff.getRequiredJEEMountName() );

		// Check unique indexes

		if( ! existingKeyUJEEMountIdx.equals( newKeyUJEEMountIdx ) ) {
			if( dictByUJEEMountIdx.containsKey( newKeyUJEEMountIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateSecApp",
					"SecAppUJEEMountIdx",
					"SecAppUJEEMountIdx",
					newKeyUJEEMountIdx );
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
						"updateSecApp",
						"Container",
						"Container",
						"SecAppCluster",
						"SecAppCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffSecAppPKey, GiKbBuffSecApp > subdict;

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
			subdict = new HashMap< GiKbBuffSecAppPKey, GiKbBuffSecApp >();
			dictByClusterIdx.put( newKeyClusterIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUJEEMountIdx.remove( existingKeyUJEEMountIdx );
		dictByUJEEMountIdx.put( newKeyUJEEMountIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteSecApp( IGiKbAuthorization Authorization,
		IGiKbSecApp iBuff )
	{
		final String S_ProcName = "GiKbRamSecAppTable.deleteSecApp() ";
		GiKbBuffSecApp Buff = (GiKbBuffSecApp)ensureRec(iBuff);
		int classCode;
		GiKbBuffSecAppPKey pkey = (GiKbBuffSecAppPKey)(Buff.getPKey());
		GiKbBuffSecApp existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSecApp",
				pkey );
		}
					schema.getTableSecForm().deleteSecFormBySecAppIdx( Authorization,
						existing.getRequiredClusterId(),
						existing.getRequiredSecAppId() );
		GiKbBuffSecAppByClusterIdxKey keyClusterIdx = (GiKbBuffSecAppByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffSecAppByUJEEMountIdxKey keyUJEEMountIdx = (GiKbBuffSecAppByUJEEMountIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByUJEEMountIdxKey();
		keyUJEEMountIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUJEEMountIdx.setRequiredJEEMountName( existing.getRequiredJEEMountName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffSecAppPKey, GiKbBuffSecApp > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByClusterIdx.get( keyClusterIdx );
		subdict.remove( pkey );

		dictByUJEEMountIdx.remove( keyUJEEMountIdx );

	}
	@Override
	public void deleteSecAppByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecAppId )
	{
		GiKbBuffSecAppPKey key = (GiKbBuffSecAppPKey)(schema.getGiKbBuffFactory().getFactorySecApp().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		deleteSecAppByIdIdx( Authorization, key );
	}

	@Override
	public void deleteSecAppByIdIdx( IGiKbAuthorization Authorization,
		IGiKbSecAppPKey PKey )
	{
		GiKbBuffSecAppPKey key = (GiKbBuffSecAppPKey)(schema.getGiKbBuffFactory().getFactorySecApp().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecAppId( PKey.getRequiredSecAppId() );
		GiKbBuffSecAppPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffSecApp cur;
		LinkedList<GiKbBuffSecApp> matchSet = new LinkedList<GiKbBuffSecApp>();
		Iterator<GiKbBuffSecApp> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecApp> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecApp)(schema.getTableSecApp().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecAppId() ));
			deleteSecApp( Authorization, cur );
		}
	}

	@Override
	public void deleteSecAppByClusterIdx( IGiKbAuthorization Authorization,
		long argClusterId )
	{
		GiKbBuffSecAppByClusterIdxKey key = (GiKbBuffSecAppByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByClusterIdxKey();
		key.setRequiredClusterId( argClusterId );
		deleteSecAppByClusterIdx( Authorization, key );
	}

	@Override
	public void deleteSecAppByClusterIdx( IGiKbAuthorization Authorization,
		IGiKbSecAppByClusterIdxKey argKey )
	{
		GiKbBuffSecApp cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecApp> matchSet = new LinkedList<GiKbBuffSecApp>();
		Iterator<GiKbBuffSecApp> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecApp> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecApp)(schema.getTableSecApp().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecAppId() ));
			deleteSecApp( Authorization, cur );
		}
	}

	@Override
	public void deleteSecAppByUJEEMountIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		String argJEEMountName )
	{
		GiKbBuffSecAppByUJEEMountIdxKey key = (GiKbBuffSecAppByUJEEMountIdxKey)schema.getGiKbBuffFactory().getFactorySecApp().newByUJEEMountIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredJEEMountName( argJEEMountName );
		deleteSecAppByUJEEMountIdx( Authorization, key );
	}

	@Override
	public void deleteSecAppByUJEEMountIdx( IGiKbAuthorization Authorization,
		IGiKbSecAppByUJEEMountIdxKey argKey )
	{
		GiKbBuffSecApp cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecApp> matchSet = new LinkedList<GiKbBuffSecApp>();
		Iterator<GiKbBuffSecApp> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecApp> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecApp)(schema.getTableSecApp().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecAppId() ));
			deleteSecApp( Authorization, cur );
		}
	}
}
