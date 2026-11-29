
// Description: Java 25 in-memory RAM DbIO implementation for SecUser.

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
 *	GiKbRamSecUserTable in-memory RAM DbIO implementation
 *	for SecUser.
 */
public class GiKbRamSecUserTable
	implements IGiKbSecUserTable
{
	private IGiKbSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				GiKbBuffSecUser > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				GiKbBuffSecUser >();
	private Map< GiKbBuffSecUserByULoginIdxKey,
			GiKbBuffSecUser > dictByULoginIdx
		= new HashMap< GiKbBuffSecUserByULoginIdxKey,
			GiKbBuffSecUser >();
	private Map< GiKbBuffSecUserByEMConfIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffSecUser >> dictByEMConfIdx
		= new HashMap< GiKbBuffSecUserByEMConfIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffSecUser >>();
	private Map< GiKbBuffSecUserByPwdResetIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffSecUser >> dictByPwdResetIdx
		= new HashMap< GiKbBuffSecUserByPwdResetIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffSecUser >>();
	private Map< GiKbBuffSecUserByDefDevIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffSecUser >> dictByDefDevIdx
		= new HashMap< GiKbBuffSecUserByDefDevIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffSecUser >>();

	public GiKbRamSecUserTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffSecUser ensureRec(IGiKbSecUser rec) {
		return (((GiKbBuffSecUserFactoryService)(schema.getGiKbBuffFactory().getFactorySecUser())).ensureRec(rec));
	}

	@Override
	public IGiKbSecUser createSecUser( IGiKbAuthorization Authorization,
		IGiKbSecUser iBuff )
	{
		final String S_ProcName = "createSecUser";
		
		GiKbBuffSecUser Buff = (GiKbBuffSecUser)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextSecUserIdGen();
		Buff.setRequiredSecUserId( pkey );
		GiKbBuffSecUserByULoginIdxKey keyULoginIdx = (GiKbBuffSecUserByULoginIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByULoginIdxKey();
		keyULoginIdx.setRequiredLoginId( Buff.getRequiredLoginId() );

		GiKbBuffSecUserByEMConfIdxKey keyEMConfIdx = (GiKbBuffSecUserByEMConfIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByEMConfIdxKey();
		keyEMConfIdx.setOptionalEMailConfirmUuid( Buff.getOptionalEMailConfirmUuid() );

		GiKbBuffSecUserByPwdResetIdxKey keyPwdResetIdx = (GiKbBuffSecUserByPwdResetIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByPwdResetIdxKey();
		keyPwdResetIdx.setOptionalPasswordResetUuid( Buff.getOptionalPasswordResetUuid() );

		GiKbBuffSecUserByDefDevIdxKey keyDefDevIdx = (GiKbBuffSecUserByDefDevIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByDefDevIdxKey();
		keyDefDevIdx.setOptionalDfltDevUserId( Buff.getOptionalDfltDevUserId() );
		keyDefDevIdx.setOptionalDfltDevName( Buff.getOptionalDfltDevName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByULoginIdx.containsKey( keyULoginIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"SecUserLoginIdx",
				"SecUserLoginIdx",
				keyULoginIdx );
		}

		// Validate foreign keys

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByULoginIdx.put( keyULoginIdx, Buff );

		Map< $implCommaIJavaOptAtomType$, GiKbBuffSecUser > subdictEMConfIdx;
		if( dictByEMConfIdx.containsKey( keyEMConfIdx ) ) {
			subdictEMConfIdx = dictByEMConfIdx.get( keyEMConfIdx );
		}
		else {
			subdictEMConfIdx = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecUser >();
			dictByEMConfIdx.put( keyEMConfIdx, subdictEMConfIdx );
		}
		subdictEMConfIdx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, GiKbBuffSecUser > subdictPwdResetIdx;
		if( dictByPwdResetIdx.containsKey( keyPwdResetIdx ) ) {
			subdictPwdResetIdx = dictByPwdResetIdx.get( keyPwdResetIdx );
		}
		else {
			subdictPwdResetIdx = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecUser >();
			dictByPwdResetIdx.put( keyPwdResetIdx, subdictPwdResetIdx );
		}
		subdictPwdResetIdx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, GiKbBuffSecUser > subdictDefDevIdx;
		if( dictByDefDevIdx.containsKey( keyDefDevIdx ) ) {
			subdictDefDevIdx = dictByDefDevIdx.get( keyDefDevIdx );
		}
		else {
			subdictDefDevIdx = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecUser >();
			dictByDefDevIdx.put( keyDefDevIdx, subdictDefDevIdx );
		}
		subdictDefDevIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbSecUser.CLASS_CODE) {
				GiKbBuffSecUser retbuff = ((GiKbBuffSecUser)(schema.getGiKbBuffFactory().getFactorySecUser().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbSecUser readDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamSecUser.readDerived";
		IGiKbSecUser buff;
		if( PKey == null ) {
			return( null );
		}
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecUser lockDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamSecUser.lockDerived";
		IGiKbSecUser buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecUser[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamSecUser.readAllDerived";
		IGiKbSecUser[] retList = new IGiKbSecUser[ dictByPKey.values().size() ];
		Iterator< GiKbBuffSecUser > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbSecUser readDerivedByULoginIdx( IGiKbAuthorization Authorization,
		String LoginId )
	{
		final String S_ProcName = "GiKbRamSecUser.readDerivedByULoginIdx";
		GiKbBuffSecUserByULoginIdxKey key = (GiKbBuffSecUserByULoginIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByULoginIdxKey();

		key.setRequiredLoginId( LoginId );
		IGiKbSecUser buff;
		if( dictByULoginIdx.containsKey( key ) ) {
			buff = dictByULoginIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecUser[] readDerivedByEMConfIdx( IGiKbAuthorization Authorization,
		UUID EMailConfirmUuid )
	{
		final String S_ProcName = "GiKbRamSecUser.readDerivedByEMConfIdx";
		GiKbBuffSecUserByEMConfIdxKey key = (GiKbBuffSecUserByEMConfIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByEMConfIdxKey();

		key.setOptionalEMailConfirmUuid( EMailConfirmUuid );
		IGiKbSecUser[] recArray;
		if( dictByEMConfIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffSecUser > subdictEMConfIdx
				= dictByEMConfIdx.get( key );
			recArray = new IGiKbSecUser[ subdictEMConfIdx.size() ];
			Iterator< GiKbBuffSecUser > iter = subdictEMConfIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffSecUser > subdictEMConfIdx
				= new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecUser >();
			dictByEMConfIdx.put( key, subdictEMConfIdx );
			recArray = new IGiKbSecUser[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecUser[] readDerivedByPwdResetIdx( IGiKbAuthorization Authorization,
		UUID PasswordResetUuid )
	{
		final String S_ProcName = "GiKbRamSecUser.readDerivedByPwdResetIdx";
		GiKbBuffSecUserByPwdResetIdxKey key = (GiKbBuffSecUserByPwdResetIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByPwdResetIdxKey();

		key.setOptionalPasswordResetUuid( PasswordResetUuid );
		IGiKbSecUser[] recArray;
		if( dictByPwdResetIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffSecUser > subdictPwdResetIdx
				= dictByPwdResetIdx.get( key );
			recArray = new IGiKbSecUser[ subdictPwdResetIdx.size() ];
			Iterator< GiKbBuffSecUser > iter = subdictPwdResetIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffSecUser > subdictPwdResetIdx
				= new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecUser >();
			dictByPwdResetIdx.put( key, subdictPwdResetIdx );
			recArray = new IGiKbSecUser[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecUser[] readDerivedByDefDevIdx( IGiKbAuthorization Authorization,
		UUID DfltDevUserId,
		String DfltDevName )
	{
		final String S_ProcName = "GiKbRamSecUser.readDerivedByDefDevIdx";
		GiKbBuffSecUserByDefDevIdxKey key = (GiKbBuffSecUserByDefDevIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByDefDevIdxKey();

		key.setOptionalDfltDevUserId( DfltDevUserId );
		key.setOptionalDfltDevName( DfltDevName );
		IGiKbSecUser[] recArray;
		if( dictByDefDevIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffSecUser > subdictDefDevIdx
				= dictByDefDevIdx.get( key );
			recArray = new IGiKbSecUser[ subdictDefDevIdx.size() ];
			Iterator< GiKbBuffSecUser > iter = subdictDefDevIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffSecUser > subdictDefDevIdx
				= new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecUser >();
			dictByDefDevIdx.put( key, subdictDefDevIdx );
			recArray = new IGiKbSecUser[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecUser readDerivedByIdIdx( IGiKbAuthorization Authorization,
		UUID SecUserId )
	{
		final String S_ProcName = "GiKbRamSecUser.readDerivedByIdIdx() ";
		IGiKbSecUser buff;
		if( dictByPKey.containsKey( SecUserId ) ) {
			buff = dictByPKey.get( SecUserId );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecUser readRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamSecUser.readRec";
		IGiKbSecUser buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecUser.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecUser lockRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbSecUser buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecUser.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecUser[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamSecUser.readAllRec";
		IGiKbSecUser buff;
		ArrayList<IGiKbSecUser> filteredList = new ArrayList<IGiKbSecUser>();
		IGiKbSecUser[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecUser.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecUser[0] ) );
	}

	@Override
	public IGiKbSecUser readRecByIdIdx( IGiKbAuthorization Authorization,
		UUID SecUserId )
	{
		final String S_ProcName = "GiKbRamSecUser.readRecByIdIdx() ";
		IGiKbSecUser buff = readDerivedByIdIdx( Authorization,
			SecUserId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecUser.CLASS_CODE ) ) {
			return( (IGiKbSecUser)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecUser readRecByULoginIdx( IGiKbAuthorization Authorization,
		String LoginId )
	{
		final String S_ProcName = "GiKbRamSecUser.readRecByULoginIdx() ";
		IGiKbSecUser buff = readDerivedByULoginIdx( Authorization,
			LoginId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecUser.CLASS_CODE ) ) {
			return( (IGiKbSecUser)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecUser[] readRecByEMConfIdx( IGiKbAuthorization Authorization,
		UUID EMailConfirmUuid )
	{
		final String S_ProcName = "GiKbRamSecUser.readRecByEMConfIdx() ";
		IGiKbSecUser buff;
		ArrayList<IGiKbSecUser> filteredList = new ArrayList<IGiKbSecUser>();
		IGiKbSecUser[] buffList = readDerivedByEMConfIdx( Authorization,
			EMailConfirmUuid );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecUser.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecUser)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecUser[0] ) );
	}

	@Override
	public IGiKbSecUser[] readRecByPwdResetIdx( IGiKbAuthorization Authorization,
		UUID PasswordResetUuid )
	{
		final String S_ProcName = "GiKbRamSecUser.readRecByPwdResetIdx() ";
		IGiKbSecUser buff;
		ArrayList<IGiKbSecUser> filteredList = new ArrayList<IGiKbSecUser>();
		IGiKbSecUser[] buffList = readDerivedByPwdResetIdx( Authorization,
			PasswordResetUuid );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecUser.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecUser)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecUser[0] ) );
	}

	@Override
	public IGiKbSecUser[] readRecByDefDevIdx( IGiKbAuthorization Authorization,
		UUID DfltDevUserId,
		String DfltDevName )
	{
		final String S_ProcName = "GiKbRamSecUser.readRecByDefDevIdx() ";
		IGiKbSecUser buff;
		ArrayList<IGiKbSecUser> filteredList = new ArrayList<IGiKbSecUser>();
		IGiKbSecUser[] buffList = readDerivedByDefDevIdx( Authorization,
			DfltDevUserId,
			DfltDevName );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecUser.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecUser)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecUser[0] ) );
	}

	public IGiKbSecUser updateSecUser( IGiKbAuthorization Authorization,
		IGiKbSecUser iBuff )
	{
		GiKbBuffSecUser Buff = (GiKbBuffSecUser)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		GiKbBuffSecUser existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateSecUser",
				"Existing record not found",
				"Existing record not found",
				"SecUser",
				"SecUser",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateSecUser",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffSecUserByULoginIdxKey existingKeyULoginIdx = (GiKbBuffSecUserByULoginIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByULoginIdxKey();
		existingKeyULoginIdx.setRequiredLoginId( existing.getRequiredLoginId() );

		GiKbBuffSecUserByULoginIdxKey newKeyULoginIdx = (GiKbBuffSecUserByULoginIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByULoginIdxKey();
		newKeyULoginIdx.setRequiredLoginId( Buff.getRequiredLoginId() );

		GiKbBuffSecUserByEMConfIdxKey existingKeyEMConfIdx = (GiKbBuffSecUserByEMConfIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByEMConfIdxKey();
		existingKeyEMConfIdx.setOptionalEMailConfirmUuid( existing.getOptionalEMailConfirmUuid() );

		GiKbBuffSecUserByEMConfIdxKey newKeyEMConfIdx = (GiKbBuffSecUserByEMConfIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByEMConfIdxKey();
		newKeyEMConfIdx.setOptionalEMailConfirmUuid( Buff.getOptionalEMailConfirmUuid() );

		GiKbBuffSecUserByPwdResetIdxKey existingKeyPwdResetIdx = (GiKbBuffSecUserByPwdResetIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByPwdResetIdxKey();
		existingKeyPwdResetIdx.setOptionalPasswordResetUuid( existing.getOptionalPasswordResetUuid() );

		GiKbBuffSecUserByPwdResetIdxKey newKeyPwdResetIdx = (GiKbBuffSecUserByPwdResetIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByPwdResetIdxKey();
		newKeyPwdResetIdx.setOptionalPasswordResetUuid( Buff.getOptionalPasswordResetUuid() );

		GiKbBuffSecUserByDefDevIdxKey existingKeyDefDevIdx = (GiKbBuffSecUserByDefDevIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByDefDevIdxKey();
		existingKeyDefDevIdx.setOptionalDfltDevUserId( existing.getOptionalDfltDevUserId() );
		existingKeyDefDevIdx.setOptionalDfltDevName( existing.getOptionalDfltDevName() );

		GiKbBuffSecUserByDefDevIdxKey newKeyDefDevIdx = (GiKbBuffSecUserByDefDevIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByDefDevIdxKey();
		newKeyDefDevIdx.setOptionalDfltDevUserId( Buff.getOptionalDfltDevUserId() );
		newKeyDefDevIdx.setOptionalDfltDevName( Buff.getOptionalDfltDevName() );

		// Check unique indexes

		if( ! existingKeyULoginIdx.equals( newKeyULoginIdx ) ) {
			if( dictByULoginIdx.containsKey( newKeyULoginIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateSecUser",
					"SecUserLoginIdx",
					"SecUserLoginIdx",
					newKeyULoginIdx );
			}
		}

		// Validate foreign keys

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, GiKbBuffSecUser > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByULoginIdx.remove( existingKeyULoginIdx );
		dictByULoginIdx.put( newKeyULoginIdx, Buff );

		subdict = dictByEMConfIdx.get( existingKeyEMConfIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByEMConfIdx.containsKey( newKeyEMConfIdx ) ) {
			subdict = dictByEMConfIdx.get( newKeyEMConfIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecUser >();
			dictByEMConfIdx.put( newKeyEMConfIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByPwdResetIdx.get( existingKeyPwdResetIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByPwdResetIdx.containsKey( newKeyPwdResetIdx ) ) {
			subdict = dictByPwdResetIdx.get( newKeyPwdResetIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecUser >();
			dictByPwdResetIdx.put( newKeyPwdResetIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByDefDevIdx.get( existingKeyDefDevIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByDefDevIdx.containsKey( newKeyDefDevIdx ) ) {
			subdict = dictByDefDevIdx.get( newKeyDefDevIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffSecUser >();
			dictByDefDevIdx.put( newKeyDefDevIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteSecUser( IGiKbAuthorization Authorization,
		IGiKbSecUser iBuff )
	{
		final String S_ProcName = "GiKbRamSecUserTable.deleteSecUser() ";
		GiKbBuffSecUser Buff = (GiKbBuffSecUser)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		GiKbBuffSecUser existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSecUser",
				pkey );
		}
					{
						GiKbBuffSecUser editBuff = (GiKbBuffSecUser)(schema.getTableSecUser().readDerivedByIdIdx( Authorization,
						existing.getRequiredSecUserId() ));
						editBuff.setOptionalLookupDefDev((UUID)null, (String)null);
						classCode = editBuff.getClassCode();
						if( classCode == IGiKbSecUser.CLASS_CODE ) {
							schema.getTableSecUser().updateSecUser( Authorization, editBuff );
						}
						else {
							throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-clear-top-dep-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
						}
					}
		GiKbBuffSecUser editSubobj = (GiKbBuffSecUser)(schema.getTableSecUser().readDerivedByIdIdx( Authorization,
			existing.getRequiredSecUserId() ));
			editSubobj.setOptionalLookupDefDev((UUID)null, (String)null);
		classCode = editSubobj.getClassCode();
		if( classCode == IGiKbSecUser.CLASS_CODE ) {
			schema.getTableSecUser().updateSecUser( Authorization, editSubobj );
		}
		else {
			throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-clear-root-subobject-refs-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
		}
		existing = editSubobj;
					schema.getTableTSecGrpMemb().deleteTSecGrpMembByUserIdx( Authorization,
						existing.getRequiredSecUserId() );
					schema.getTableSecGrpMemb().deleteSecGrpMembByUserIdx( Authorization,
						existing.getRequiredSecUserId() );
					schema.getTableSecSession().deleteSecSessionBySecUserIdx( Authorization,
						existing.getRequiredSecUserId() );
					schema.getTableSecSession().deleteSecSessionBySecProxyIdx( Authorization,
						existing.getRequiredSecUserId() );
					schema.getTableSecDevice().deleteSecDeviceByUserIdx( Authorization,
						existing.getRequiredSecUserId() );
		GiKbBuffSecUserByULoginIdxKey keyULoginIdx = (GiKbBuffSecUserByULoginIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByULoginIdxKey();
		keyULoginIdx.setRequiredLoginId( existing.getRequiredLoginId() );

		GiKbBuffSecUserByEMConfIdxKey keyEMConfIdx = (GiKbBuffSecUserByEMConfIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByEMConfIdxKey();
		keyEMConfIdx.setOptionalEMailConfirmUuid( existing.getOptionalEMailConfirmUuid() );

		GiKbBuffSecUserByPwdResetIdxKey keyPwdResetIdx = (GiKbBuffSecUserByPwdResetIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByPwdResetIdxKey();
		keyPwdResetIdx.setOptionalPasswordResetUuid( existing.getOptionalPasswordResetUuid() );

		GiKbBuffSecUserByDefDevIdxKey keyDefDevIdx = (GiKbBuffSecUserByDefDevIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByDefDevIdxKey();
		keyDefDevIdx.setOptionalDfltDevUserId( existing.getOptionalDfltDevUserId() );
		keyDefDevIdx.setOptionalDfltDevName( existing.getOptionalDfltDevName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, GiKbBuffSecUser > subdict;

		dictByPKey.remove( pkey );

		dictByULoginIdx.remove( keyULoginIdx );

		subdict = dictByEMConfIdx.get( keyEMConfIdx );
		subdict.remove( pkey );

		subdict = dictByPwdResetIdx.get( keyPwdResetIdx );
		subdict.remove( pkey );

		subdict = dictByDefDevIdx.get( keyDefDevIdx );
		subdict.remove( pkey );

	}
	@Override
	public void deleteSecUserByIdIdx( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffSecUser cur;
		LinkedList<GiKbBuffSecUser> matchSet = new LinkedList<GiKbBuffSecUser>();
		Iterator<GiKbBuffSecUser> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecUser> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecUser)(schema.getTableSecUser().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecUserId() ));
			deleteSecUser( Authorization, cur );
		}
	}

	@Override
	public void deleteSecUserByULoginIdx( IGiKbAuthorization Authorization,
		String argLoginId )
	{
		GiKbBuffSecUserByULoginIdxKey key = (GiKbBuffSecUserByULoginIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByULoginIdxKey();
		key.setRequiredLoginId( argLoginId );
		deleteSecUserByULoginIdx( Authorization, key );
	}

	@Override
	public void deleteSecUserByULoginIdx( IGiKbAuthorization Authorization,
		IGiKbSecUserByULoginIdxKey argKey )
	{
		GiKbBuffSecUser cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecUser> matchSet = new LinkedList<GiKbBuffSecUser>();
		Iterator<GiKbBuffSecUser> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecUser> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecUser)(schema.getTableSecUser().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecUserId() ));
			deleteSecUser( Authorization, cur );
		}
	}

	@Override
	public void deleteSecUserByEMConfIdx( IGiKbAuthorization Authorization,
		UUID argEMailConfirmUuid )
	{
		GiKbBuffSecUserByEMConfIdxKey key = (GiKbBuffSecUserByEMConfIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByEMConfIdxKey();
		key.setOptionalEMailConfirmUuid( argEMailConfirmUuid );
		deleteSecUserByEMConfIdx( Authorization, key );
	}

	@Override
	public void deleteSecUserByEMConfIdx( IGiKbAuthorization Authorization,
		IGiKbSecUserByEMConfIdxKey argKey )
	{
		GiKbBuffSecUser cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalEMailConfirmUuid() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecUser> matchSet = new LinkedList<GiKbBuffSecUser>();
		Iterator<GiKbBuffSecUser> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecUser> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecUser)(schema.getTableSecUser().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecUserId() ));
			deleteSecUser( Authorization, cur );
		}
	}

	@Override
	public void deleteSecUserByPwdResetIdx( IGiKbAuthorization Authorization,
		UUID argPasswordResetUuid )
	{
		GiKbBuffSecUserByPwdResetIdxKey key = (GiKbBuffSecUserByPwdResetIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByPwdResetIdxKey();
		key.setOptionalPasswordResetUuid( argPasswordResetUuid );
		deleteSecUserByPwdResetIdx( Authorization, key );
	}

	@Override
	public void deleteSecUserByPwdResetIdx( IGiKbAuthorization Authorization,
		IGiKbSecUserByPwdResetIdxKey argKey )
	{
		GiKbBuffSecUser cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalPasswordResetUuid() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecUser> matchSet = new LinkedList<GiKbBuffSecUser>();
		Iterator<GiKbBuffSecUser> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecUser> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecUser)(schema.getTableSecUser().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecUserId() ));
			deleteSecUser( Authorization, cur );
		}
	}

	@Override
	public void deleteSecUserByDefDevIdx( IGiKbAuthorization Authorization,
		UUID argDfltDevUserId,
		String argDfltDevName )
	{
		GiKbBuffSecUserByDefDevIdxKey key = (GiKbBuffSecUserByDefDevIdxKey)schema.getGiKbBuffFactory().getFactorySecUser().newByDefDevIdxKey();
		key.setOptionalDfltDevUserId( argDfltDevUserId );
		key.setOptionalDfltDevName( argDfltDevName );
		deleteSecUserByDefDevIdx( Authorization, key );
	}

	@Override
	public void deleteSecUserByDefDevIdx( IGiKbAuthorization Authorization,
		IGiKbSecUserByDefDevIdxKey argKey )
	{
		GiKbBuffSecUser cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalDfltDevUserId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalDfltDevName() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecUser> matchSet = new LinkedList<GiKbBuffSecUser>();
		Iterator<GiKbBuffSecUser> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecUser> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecUser)(schema.getTableSecUser().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecUserId() ));
			deleteSecUser( Authorization, cur );
		}
	}
}
