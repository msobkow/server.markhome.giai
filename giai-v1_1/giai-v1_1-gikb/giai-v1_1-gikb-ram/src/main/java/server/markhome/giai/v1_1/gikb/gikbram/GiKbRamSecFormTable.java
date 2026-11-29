
// Description: Java 25 in-memory RAM DbIO implementation for SecForm.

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
 *	GiKbRamSecFormTable in-memory RAM DbIO implementation
 *	for SecForm.
 */
public class GiKbRamSecFormTable
	implements IGiKbSecFormTable
{
	private IGiKbSchema schema;
	private Map< IGiKbSecFormPKey,
				GiKbBuffSecForm > dictByPKey
		= new HashMap< IGiKbSecFormPKey,
				GiKbBuffSecForm >();
	private Map< GiKbBuffSecFormByClusterIdxKey,
				Map< GiKbBuffSecFormPKey,
					GiKbBuffSecForm >> dictByClusterIdx
		= new HashMap< GiKbBuffSecFormByClusterIdxKey,
				Map< GiKbBuffSecFormPKey,
					GiKbBuffSecForm >>();
	private Map< GiKbBuffSecFormBySecAppIdxKey,
				Map< GiKbBuffSecFormPKey,
					GiKbBuffSecForm >> dictBySecAppIdx
		= new HashMap< GiKbBuffSecFormBySecAppIdxKey,
				Map< GiKbBuffSecFormPKey,
					GiKbBuffSecForm >>();
	private Map< GiKbBuffSecFormByUJEEServletIdxKey,
			GiKbBuffSecForm > dictByUJEEServletIdx
		= new HashMap< GiKbBuffSecFormByUJEEServletIdxKey,
			GiKbBuffSecForm >();

	public GiKbRamSecFormTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffSecForm ensureRec(IGiKbSecForm rec) {
		return (((GiKbBuffSecFormFactoryService)(schema.getGiKbBuffFactory().getFactorySecForm())).ensureRec(rec));
	}

	@Override
	public IGiKbSecForm createSecForm( IGiKbAuthorization Authorization,
		IGiKbSecForm iBuff )
	{
		final String S_ProcName = "createSecForm";
		
		GiKbBuffSecForm Buff = (GiKbBuffSecForm)ensureRec(iBuff);
		GiKbBuffSecFormPKey pkey = (GiKbBuffSecFormPKey)(schema.getGiKbBuffFactory().getFactorySecForm().newPKey());
		pkey.setRequiredClusterId(Buff.getRequiredClusterId());
		pkey.setRequiredClusterId( Buff.getRequiredClusterId() );
		pkey.setRequiredSecFormId( schema.nextSecFormIdGen() );
		Buff.setRequiredOwnerCluster( pkey.getRequiredClusterId() );
		Buff.setRequiredClusterId( pkey.getRequiredClusterId() );
		Buff.setRequiredSecFormId( pkey.getRequiredSecFormId() );
		GiKbBuffSecFormByClusterIdxKey keyClusterIdx = (GiKbBuffSecFormByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecForm().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffSecFormBySecAppIdxKey keySecAppIdx = (GiKbBuffSecFormBySecAppIdxKey)schema.getGiKbBuffFactory().getFactorySecForm().newBySecAppIdxKey();
		keySecAppIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keySecAppIdx.setRequiredSecAppId( Buff.getRequiredSecAppId() );

		GiKbBuffSecFormByUJEEServletIdxKey keyUJEEServletIdx = (GiKbBuffSecFormByUJEEServletIdxKey)schema.getGiKbBuffFactory().getFactorySecForm().newByUJEEServletIdxKey();
		keyUJEEServletIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyUJEEServletIdx.setRequiredSecAppId( Buff.getRequiredSecAppId() );
		keyUJEEServletIdx.setRequiredJEEServletMapName( Buff.getRequiredJEEServletMapName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUJEEServletIdx.containsKey( keyUJEEServletIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"SecFormUJEEServletIdx",
				"SecFormUJEEServletIdx",
				keyUJEEServletIdx );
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
						"SecFormCluster",
						"SecFormCluster",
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
				if( null == schema.getTableSecApp().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId(),
						Buff.getRequiredSecAppId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"SecFormApplication",
						"SecFormApplication",
						"SecApp",
						"SecApp",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffSecFormPKey, GiKbBuffSecForm > subdictClusterIdx;
		if( dictByClusterIdx.containsKey( keyClusterIdx ) ) {
			subdictClusterIdx = dictByClusterIdx.get( keyClusterIdx );
		}
		else {
			subdictClusterIdx = new HashMap< GiKbBuffSecFormPKey, GiKbBuffSecForm >();
			dictByClusterIdx.put( keyClusterIdx, subdictClusterIdx );
		}
		subdictClusterIdx.put( pkey, Buff );

		Map< GiKbBuffSecFormPKey, GiKbBuffSecForm > subdictSecAppIdx;
		if( dictBySecAppIdx.containsKey( keySecAppIdx ) ) {
			subdictSecAppIdx = dictBySecAppIdx.get( keySecAppIdx );
		}
		else {
			subdictSecAppIdx = new HashMap< GiKbBuffSecFormPKey, GiKbBuffSecForm >();
			dictBySecAppIdx.put( keySecAppIdx, subdictSecAppIdx );
		}
		subdictSecAppIdx.put( pkey, Buff );

		dictByUJEEServletIdx.put( keyUJEEServletIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbSecForm.CLASS_CODE) {
				GiKbBuffSecForm retbuff = ((GiKbBuffSecForm)(schema.getGiKbBuffFactory().getFactorySecForm().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbSecForm readDerived( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecFormId )
	{
		{	$implCommaIJavaOptAtomType$ testClusterId = ClusterId;
			if (testClusterId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testSecFormId = SecFormId;
			if (testSecFormId == null) {
				return( null );
			}
		}
		GiKbBuffSecFormPKey key = (GiKbBuffSecFormPKey)(schema.getGiKbBuffFactory().getFactorySecForm().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecFormId( SecFormId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbSecForm readDerived( IGiKbAuthorization Authorization,
		IGiKbSecFormPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecForm.readDerived";
		GiKbBuffSecFormPKey key = (GiKbBuffSecFormPKey)(schema.getGiKbBuffFactory().getFactorySecForm().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecFormId( PKey.getRequiredSecFormId() );
		IGiKbSecForm buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecForm lockDerived( IGiKbAuthorization Authorization,
		IGiKbSecFormPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecForm.lockDerived";
		GiKbBuffSecFormPKey key = (GiKbBuffSecFormPKey)(schema.getGiKbBuffFactory().getFactorySecForm().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecFormId( PKey.getRequiredSecFormId() );
		IGiKbSecForm buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecForm[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamSecForm.readAllDerived";
		IGiKbSecForm[] retList = new IGiKbSecForm[ dictByPKey.values().size() ];
		Iterator< GiKbBuffSecForm > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbSecForm[] readDerivedByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamSecForm.readDerivedByClusterIdx";
		GiKbBuffSecFormByClusterIdxKey key = (GiKbBuffSecFormByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecForm().newByClusterIdxKey();

		key.setRequiredClusterId( ClusterId );
		IGiKbSecForm[] recArray;
		if( dictByClusterIdx.containsKey( key ) ) {
			Map< GiKbBuffSecFormPKey, GiKbBuffSecForm > subdictClusterIdx
				= dictByClusterIdx.get( key );
			recArray = new IGiKbSecForm[ subdictClusterIdx.size() ];
			Iterator< GiKbBuffSecForm > iter = subdictClusterIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecFormPKey, GiKbBuffSecForm > subdictClusterIdx
				= new HashMap< GiKbBuffSecFormPKey, GiKbBuffSecForm >();
			dictByClusterIdx.put( key, subdictClusterIdx );
			recArray = new IGiKbSecForm[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecForm[] readDerivedBySecAppIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecAppId )
	{
		final String S_ProcName = "GiKbRamSecForm.readDerivedBySecAppIdx";
		GiKbBuffSecFormBySecAppIdxKey key = (GiKbBuffSecFormBySecAppIdxKey)schema.getGiKbBuffFactory().getFactorySecForm().newBySecAppIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		IGiKbSecForm[] recArray;
		if( dictBySecAppIdx.containsKey( key ) ) {
			Map< GiKbBuffSecFormPKey, GiKbBuffSecForm > subdictSecAppIdx
				= dictBySecAppIdx.get( key );
			recArray = new IGiKbSecForm[ subdictSecAppIdx.size() ];
			Iterator< GiKbBuffSecForm > iter = subdictSecAppIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecFormPKey, GiKbBuffSecForm > subdictSecAppIdx
				= new HashMap< GiKbBuffSecFormPKey, GiKbBuffSecForm >();
			dictBySecAppIdx.put( key, subdictSecAppIdx );
			recArray = new IGiKbSecForm[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecForm readDerivedByUJEEServletIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecAppId,
		String JEEServletMapName )
	{
		final String S_ProcName = "GiKbRamSecForm.readDerivedByUJEEServletIdx";
		GiKbBuffSecFormByUJEEServletIdxKey key = (GiKbBuffSecFormByUJEEServletIdxKey)schema.getGiKbBuffFactory().getFactorySecForm().newByUJEEServletIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecAppId( SecAppId );
		key.setRequiredJEEServletMapName( JEEServletMapName );
		IGiKbSecForm buff;
		if( dictByUJEEServletIdx.containsKey( key ) ) {
			buff = dictByUJEEServletIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecForm readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecFormId )
	{
		final String S_ProcName = "GiKbRamSecForm.readDerivedByIdIdx() ";
		GiKbBuffSecFormPKey key = (GiKbBuffSecFormPKey)(schema.getGiKbBuffFactory().getFactorySecForm().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecFormId( SecFormId );
		IGiKbSecForm buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecForm readRec( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecFormId )
	{
		GiKbBuffSecFormPKey key = (GiKbBuffSecFormPKey)(schema.getGiKbBuffFactory().getFactorySecForm().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecFormId( SecFormId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbSecForm readRec( IGiKbAuthorization Authorization,
		IGiKbSecFormPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecForm.readRec";
		IGiKbSecForm buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecForm.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecForm lockRec( IGiKbAuthorization Authorization,
		IGiKbSecFormPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbSecForm buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecForm.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecForm[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamSecForm.readAllRec";
		IGiKbSecForm buff;
		ArrayList<IGiKbSecForm> filteredList = new ArrayList<IGiKbSecForm>();
		IGiKbSecForm[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecForm.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecForm[0] ) );
	}

	@Override
	public IGiKbSecForm readRecByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecFormId )
	{
		final String S_ProcName = "GiKbRamSecForm.readRecByIdIdx() ";
		IGiKbSecForm buff = readDerivedByIdIdx( Authorization,
			ClusterId,
			SecFormId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecForm.CLASS_CODE ) ) {
			return( (IGiKbSecForm)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecForm[] readRecByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamSecForm.readRecByClusterIdx() ";
		IGiKbSecForm buff;
		ArrayList<IGiKbSecForm> filteredList = new ArrayList<IGiKbSecForm>();
		IGiKbSecForm[] buffList = readDerivedByClusterIdx( Authorization,
			ClusterId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecForm.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecForm)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecForm[0] ) );
	}

	@Override
	public IGiKbSecForm[] readRecBySecAppIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecAppId )
	{
		final String S_ProcName = "GiKbRamSecForm.readRecBySecAppIdx() ";
		IGiKbSecForm buff;
		ArrayList<IGiKbSecForm> filteredList = new ArrayList<IGiKbSecForm>();
		IGiKbSecForm[] buffList = readDerivedBySecAppIdx( Authorization,
			ClusterId,
			SecAppId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecForm.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecForm)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecForm[0] ) );
	}

	@Override
	public IGiKbSecForm readRecByUJEEServletIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecAppId,
		String JEEServletMapName )
	{
		final String S_ProcName = "GiKbRamSecForm.readRecByUJEEServletIdx() ";
		IGiKbSecForm buff = readDerivedByUJEEServletIdx( Authorization,
			ClusterId,
			SecAppId,
			JEEServletMapName );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecForm.CLASS_CODE ) ) {
			return( (IGiKbSecForm)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecForm updateSecForm( IGiKbAuthorization Authorization,
		IGiKbSecForm iBuff )
	{
		GiKbBuffSecForm Buff = (GiKbBuffSecForm)ensureRec(iBuff);
		GiKbBuffSecFormPKey pkey = (GiKbBuffSecFormPKey)(schema.getGiKbBuffFactory().getFactorySecForm().newPKey());
		pkey = (GiKbBuffSecFormPKey)Buff.getPKey();
		GiKbBuffSecForm existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateSecForm",
				"Existing record not found",
				"Existing record not found",
				"SecForm",
				"SecForm",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateSecForm",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffSecFormByClusterIdxKey existingKeyClusterIdx = (GiKbBuffSecFormByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecForm().newByClusterIdxKey();
		existingKeyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffSecFormByClusterIdxKey newKeyClusterIdx = (GiKbBuffSecFormByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecForm().newByClusterIdxKey();
		newKeyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffSecFormBySecAppIdxKey existingKeySecAppIdx = (GiKbBuffSecFormBySecAppIdxKey)schema.getGiKbBuffFactory().getFactorySecForm().newBySecAppIdxKey();
		existingKeySecAppIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeySecAppIdx.setRequiredSecAppId( existing.getRequiredSecAppId() );

		GiKbBuffSecFormBySecAppIdxKey newKeySecAppIdx = (GiKbBuffSecFormBySecAppIdxKey)schema.getGiKbBuffFactory().getFactorySecForm().newBySecAppIdxKey();
		newKeySecAppIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeySecAppIdx.setRequiredSecAppId( Buff.getRequiredSecAppId() );

		GiKbBuffSecFormByUJEEServletIdxKey existingKeyUJEEServletIdx = (GiKbBuffSecFormByUJEEServletIdxKey)schema.getGiKbBuffFactory().getFactorySecForm().newByUJEEServletIdxKey();
		existingKeyUJEEServletIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyUJEEServletIdx.setRequiredSecAppId( existing.getRequiredSecAppId() );
		existingKeyUJEEServletIdx.setRequiredJEEServletMapName( existing.getRequiredJEEServletMapName() );

		GiKbBuffSecFormByUJEEServletIdxKey newKeyUJEEServletIdx = (GiKbBuffSecFormByUJEEServletIdxKey)schema.getGiKbBuffFactory().getFactorySecForm().newByUJEEServletIdxKey();
		newKeyUJEEServletIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyUJEEServletIdx.setRequiredSecAppId( Buff.getRequiredSecAppId() );
		newKeyUJEEServletIdx.setRequiredJEEServletMapName( Buff.getRequiredJEEServletMapName() );

		// Check unique indexes

		if( ! existingKeyUJEEServletIdx.equals( newKeyUJEEServletIdx ) ) {
			if( dictByUJEEServletIdx.containsKey( newKeyUJEEServletIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateSecForm",
					"SecFormUJEEServletIdx",
					"SecFormUJEEServletIdx",
					newKeyUJEEServletIdx );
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
						"updateSecForm",
						"Owner",
						"Owner",
						"SecFormCluster",
						"SecFormCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableSecApp().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId(),
						Buff.getRequiredSecAppId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateSecForm",
						"Container",
						"Container",
						"SecFormApplication",
						"SecFormApplication",
						"SecApp",
						"SecApp",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffSecFormPKey, GiKbBuffSecForm > subdict;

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
			subdict = new HashMap< GiKbBuffSecFormPKey, GiKbBuffSecForm >();
			dictByClusterIdx.put( newKeyClusterIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictBySecAppIdx.get( existingKeySecAppIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictBySecAppIdx.containsKey( newKeySecAppIdx ) ) {
			subdict = dictBySecAppIdx.get( newKeySecAppIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffSecFormPKey, GiKbBuffSecForm >();
			dictBySecAppIdx.put( newKeySecAppIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUJEEServletIdx.remove( existingKeyUJEEServletIdx );
		dictByUJEEServletIdx.put( newKeyUJEEServletIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteSecForm( IGiKbAuthorization Authorization,
		IGiKbSecForm iBuff )
	{
		final String S_ProcName = "GiKbRamSecFormTable.deleteSecForm() ";
		GiKbBuffSecForm Buff = (GiKbBuffSecForm)ensureRec(iBuff);
		int classCode;
		GiKbBuffSecFormPKey pkey = (GiKbBuffSecFormPKey)(Buff.getPKey());
		GiKbBuffSecForm existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSecForm",
				pkey );
		}
		GiKbBuffSecFormByClusterIdxKey keyClusterIdx = (GiKbBuffSecFormByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecForm().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffSecFormBySecAppIdxKey keySecAppIdx = (GiKbBuffSecFormBySecAppIdxKey)schema.getGiKbBuffFactory().getFactorySecForm().newBySecAppIdxKey();
		keySecAppIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keySecAppIdx.setRequiredSecAppId( existing.getRequiredSecAppId() );

		GiKbBuffSecFormByUJEEServletIdxKey keyUJEEServletIdx = (GiKbBuffSecFormByUJEEServletIdxKey)schema.getGiKbBuffFactory().getFactorySecForm().newByUJEEServletIdxKey();
		keyUJEEServletIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUJEEServletIdx.setRequiredSecAppId( existing.getRequiredSecAppId() );
		keyUJEEServletIdx.setRequiredJEEServletMapName( existing.getRequiredJEEServletMapName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffSecFormPKey, GiKbBuffSecForm > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByClusterIdx.get( keyClusterIdx );
		subdict.remove( pkey );

		subdict = dictBySecAppIdx.get( keySecAppIdx );
		subdict.remove( pkey );

		dictByUJEEServletIdx.remove( keyUJEEServletIdx );

	}
	@Override
	public void deleteSecFormByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecFormId )
	{
		GiKbBuffSecFormPKey key = (GiKbBuffSecFormPKey)(schema.getGiKbBuffFactory().getFactorySecForm().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecFormId( SecFormId );
		deleteSecFormByIdIdx( Authorization, key );
	}

	@Override
	public void deleteSecFormByIdIdx( IGiKbAuthorization Authorization,
		IGiKbSecFormPKey PKey )
	{
		GiKbBuffSecFormPKey key = (GiKbBuffSecFormPKey)(schema.getGiKbBuffFactory().getFactorySecForm().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecFormId( PKey.getRequiredSecFormId() );
		GiKbBuffSecFormPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffSecForm cur;
		LinkedList<GiKbBuffSecForm> matchSet = new LinkedList<GiKbBuffSecForm>();
		Iterator<GiKbBuffSecForm> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecForm> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecForm)(schema.getTableSecForm().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecFormId() ));
			deleteSecForm( Authorization, cur );
		}
	}

	@Override
	public void deleteSecFormByClusterIdx( IGiKbAuthorization Authorization,
		long argClusterId )
	{
		GiKbBuffSecFormByClusterIdxKey key = (GiKbBuffSecFormByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecForm().newByClusterIdxKey();
		key.setRequiredClusterId( argClusterId );
		deleteSecFormByClusterIdx( Authorization, key );
	}

	@Override
	public void deleteSecFormByClusterIdx( IGiKbAuthorization Authorization,
		IGiKbSecFormByClusterIdxKey argKey )
	{
		GiKbBuffSecForm cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecForm> matchSet = new LinkedList<GiKbBuffSecForm>();
		Iterator<GiKbBuffSecForm> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecForm> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecForm)(schema.getTableSecForm().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecFormId() ));
			deleteSecForm( Authorization, cur );
		}
	}

	@Override
	public void deleteSecFormBySecAppIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecAppId )
	{
		GiKbBuffSecFormBySecAppIdxKey key = (GiKbBuffSecFormBySecAppIdxKey)schema.getGiKbBuffFactory().getFactorySecForm().newBySecAppIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredSecAppId( argSecAppId );
		deleteSecFormBySecAppIdx( Authorization, key );
	}

	@Override
	public void deleteSecFormBySecAppIdx( IGiKbAuthorization Authorization,
		IGiKbSecFormBySecAppIdxKey argKey )
	{
		GiKbBuffSecForm cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecForm> matchSet = new LinkedList<GiKbBuffSecForm>();
		Iterator<GiKbBuffSecForm> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecForm> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecForm)(schema.getTableSecForm().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecFormId() ));
			deleteSecForm( Authorization, cur );
		}
	}

	@Override
	public void deleteSecFormByUJEEServletIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		int argSecAppId,
		String argJEEServletMapName )
	{
		GiKbBuffSecFormByUJEEServletIdxKey key = (GiKbBuffSecFormByUJEEServletIdxKey)schema.getGiKbBuffFactory().getFactorySecForm().newByUJEEServletIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredSecAppId( argSecAppId );
		key.setRequiredJEEServletMapName( argJEEServletMapName );
		deleteSecFormByUJEEServletIdx( Authorization, key );
	}

	@Override
	public void deleteSecFormByUJEEServletIdx( IGiKbAuthorization Authorization,
		IGiKbSecFormByUJEEServletIdxKey argKey )
	{
		GiKbBuffSecForm cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecForm> matchSet = new LinkedList<GiKbBuffSecForm>();
		Iterator<GiKbBuffSecForm> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecForm> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecForm)(schema.getTableSecForm().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecFormId() ));
			deleteSecForm( Authorization, cur );
		}
	}
}
