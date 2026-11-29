
// Description: Java 25 in-memory RAM DbIO implementation for SecUser.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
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

package server.markhome.giai.v1_1.secure.secureram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secure.buff.*;
import server.markhome.giai.v1_1.internet.internet.buff.*;
import server.markhome.giai.v1_1.busmodel.busmodel.buff.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;

/*
 *	SecureRamSecUserTable in-memory RAM DbIO implementation
 *	for SecUser.
 */
public class SecureRamSecUserTable
	implements ISecureSecUserTable
{
	private ISecureSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				SecureBuffSecUser > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				SecureBuffSecUser >();
	private Map< SecureBuffSecUserByULoginIdxKey,
			SecureBuffSecUser > dictByULoginIdx
		= new HashMap< SecureBuffSecUserByULoginIdxKey,
			SecureBuffSecUser >();
	private Map< SecureBuffSecUserByEMAddrIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					SecureBuffSecUser >> dictByEMAddrIdx
		= new HashMap< SecureBuffSecUserByEMAddrIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					SecureBuffSecUser >>();

	public SecureRamSecUserTable( ISecureSchema argSchema ) {
		schema = argSchema;
	}

	public SecureBuffSecUser ensureRec(ISecureSecUser rec) {
		return (((SecureBuffSecUserFactoryService)(schema.getSecureBuffFactory().getFactorySecUser())).ensureRec(rec));
	}

	@Override
	public ISecureSecUser createSecUser( ISecureAuthorization Authorization,
		ISecureSecUser iBuff )
	{
		final String S_ProcName = "createSecUser";
		
		SecureBuffSecUser Buff = (SecureBuffSecUser)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextSecUserIdGen();
		Buff.setRequiredSecUserId( pkey );
		SecureBuffSecUserByULoginIdxKey keyULoginIdx = (SecureBuffSecUserByULoginIdxKey)schema.getSecureBuffFactory().getFactorySecUser().newByULoginIdxKey();
		keyULoginIdx.setRequiredLoginId( Buff.getRequiredLoginId() );

		SecureBuffSecUserByEMAddrIdxKey keyEMAddrIdx = (SecureBuffSecUserByEMAddrIdxKey)schema.getSecureBuffFactory().getFactorySecUser().newByEMAddrIdxKey();
		keyEMAddrIdx.setRequiredEMailAddress( Buff.getRequiredEMailAddress() );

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

		Map< $implCommaIJavaOptAtomType$, SecureBuffSecUser > subdictEMAddrIdx;
		if( dictByEMAddrIdx.containsKey( keyEMAddrIdx ) ) {
			subdictEMAddrIdx = dictByEMAddrIdx.get( keyEMAddrIdx );
		}
		else {
			subdictEMAddrIdx = new HashMap< $implCommaIJavaOptAtomType$, SecureBuffSecUser >();
			dictByEMAddrIdx.put( keyEMAddrIdx, subdictEMAddrIdx );
		}
		subdictEMAddrIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == ISecureSecUser.CLASS_CODE) {
				SecureBuffSecUser retbuff = ((SecureBuffSecUser)(schema.getSecureBuffFactory().getFactorySecUser().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public ISecureSecUser readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamSecUser.readDerived";
		ISecureSecUser buff;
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
	public ISecureSecUser lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamSecUser.lockDerived";
		ISecureSecUser buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecUser[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "SecureRamSecUser.readAllDerived";
		ISecureSecUser[] retList = new ISecureSecUser[ dictByPKey.values().size() ];
		Iterator< SecureBuffSecUser > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public ISecureSecUser readDerivedByULoginIdx( ISecureAuthorization Authorization,
		String LoginId )
	{
		final String S_ProcName = "SecureRamSecUser.readDerivedByULoginIdx";
		SecureBuffSecUserByULoginIdxKey key = (SecureBuffSecUserByULoginIdxKey)schema.getSecureBuffFactory().getFactorySecUser().newByULoginIdxKey();

		key.setRequiredLoginId( LoginId );
		ISecureSecUser buff;
		if( dictByULoginIdx.containsKey( key ) ) {
			buff = dictByULoginIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecUser[] readDerivedByEMAddrIdx( ISecureAuthorization Authorization,
		String EMailAddress )
	{
		final String S_ProcName = "SecureRamSecUser.readDerivedByEMAddrIdx";
		SecureBuffSecUserByEMAddrIdxKey key = (SecureBuffSecUserByEMAddrIdxKey)schema.getSecureBuffFactory().getFactorySecUser().newByEMAddrIdxKey();

		key.setRequiredEMailAddress( EMailAddress );
		ISecureSecUser[] recArray;
		if( dictByEMAddrIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, SecureBuffSecUser > subdictEMAddrIdx
				= dictByEMAddrIdx.get( key );
			recArray = new ISecureSecUser[ subdictEMAddrIdx.size() ];
			Iterator< SecureBuffSecUser > iter = subdictEMAddrIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, SecureBuffSecUser > subdictEMAddrIdx
				= new HashMap< $implCommaIJavaOptAtomType$, SecureBuffSecUser >();
			dictByEMAddrIdx.put( key, subdictEMAddrIdx );
			recArray = new ISecureSecUser[0];
		}
		return( recArray );
	}

	@Override
	public ISecureSecUser readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SecUserId )
	{
		final String S_ProcName = "SecureRamSecUser.readDerivedByIdIdx() ";
		ISecureSecUser buff;
		if( dictByPKey.containsKey( SecUserId ) ) {
			buff = dictByPKey.get( SecUserId );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecUser readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamSecUser.readRec";
		ISecureSecUser buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureSecUser.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecUser lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		ISecureSecUser buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureSecUser.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecUser[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "SecureRamSecUser.readAllRec";
		ISecureSecUser buff;
		ArrayList<ISecureSecUser> filteredList = new ArrayList<ISecureSecUser>();
		ISecureSecUser[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureSecUser.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new ISecureSecUser[0] ) );
	}

	@Override
	public ISecureSecUser readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SecUserId )
	{
		final String S_ProcName = "SecureRamSecUser.readRecByIdIdx() ";
		ISecureSecUser buff = readDerivedByIdIdx( Authorization,
			SecUserId );
		if( ( buff != null ) && ( buff.getClassCode() == ISecureSecUser.CLASS_CODE ) ) {
			return( (ISecureSecUser)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public ISecureSecUser readRecByULoginIdx( ISecureAuthorization Authorization,
		String LoginId )
	{
		final String S_ProcName = "SecureRamSecUser.readRecByULoginIdx() ";
		ISecureSecUser buff = readDerivedByULoginIdx( Authorization,
			LoginId );
		if( ( buff != null ) && ( buff.getClassCode() == ISecureSecUser.CLASS_CODE ) ) {
			return( (ISecureSecUser)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public ISecureSecUser[] readRecByEMAddrIdx( ISecureAuthorization Authorization,
		String EMailAddress )
	{
		final String S_ProcName = "SecureRamSecUser.readRecByEMAddrIdx() ";
		ISecureSecUser buff;
		ArrayList<ISecureSecUser> filteredList = new ArrayList<ISecureSecUser>();
		ISecureSecUser[] buffList = readDerivedByEMAddrIdx( Authorization,
			EMailAddress );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureSecUser.CLASS_CODE ) ) {
				filteredList.add( (ISecureSecUser)buff );
			}
		}
		return( filteredList.toArray( new ISecureSecUser[0] ) );
	}

	public ISecureSecUser updateSecUser( ISecureAuthorization Authorization,
		ISecureSecUser iBuff )
	{
		SecureBuffSecUser Buff = (SecureBuffSecUser)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		SecureBuffSecUser existing = dictByPKey.get( pkey );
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
		SecureBuffSecUserByULoginIdxKey existingKeyULoginIdx = (SecureBuffSecUserByULoginIdxKey)schema.getSecureBuffFactory().getFactorySecUser().newByULoginIdxKey();
		existingKeyULoginIdx.setRequiredLoginId( existing.getRequiredLoginId() );

		SecureBuffSecUserByULoginIdxKey newKeyULoginIdx = (SecureBuffSecUserByULoginIdxKey)schema.getSecureBuffFactory().getFactorySecUser().newByULoginIdxKey();
		newKeyULoginIdx.setRequiredLoginId( Buff.getRequiredLoginId() );

		SecureBuffSecUserByEMAddrIdxKey existingKeyEMAddrIdx = (SecureBuffSecUserByEMAddrIdxKey)schema.getSecureBuffFactory().getFactorySecUser().newByEMAddrIdxKey();
		existingKeyEMAddrIdx.setRequiredEMailAddress( existing.getRequiredEMailAddress() );

		SecureBuffSecUserByEMAddrIdxKey newKeyEMAddrIdx = (SecureBuffSecUserByEMAddrIdxKey)schema.getSecureBuffFactory().getFactorySecUser().newByEMAddrIdxKey();
		newKeyEMAddrIdx.setRequiredEMailAddress( Buff.getRequiredEMailAddress() );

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

		Map< $implCommaIJavaOptAtomType$, SecureBuffSecUser > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByULoginIdx.remove( existingKeyULoginIdx );
		dictByULoginIdx.put( newKeyULoginIdx, Buff );

		subdict = dictByEMAddrIdx.get( existingKeyEMAddrIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByEMAddrIdx.containsKey( newKeyEMAddrIdx ) ) {
			subdict = dictByEMAddrIdx.get( newKeyEMAddrIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, SecureBuffSecUser >();
			dictByEMAddrIdx.put( newKeyEMAddrIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteSecUser( ISecureAuthorization Authorization,
		ISecureSecUser iBuff )
	{
		final String S_ProcName = "SecureRamSecUserTable.deleteSecUser() ";
		SecureBuffSecUser Buff = (SecureBuffSecUser)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		SecureBuffSecUser existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSecUser",
				pkey );
		}
					schema.getTableSecUserPassword().deleteSecUserPasswordByIdIdx( Authorization,
						existing.getRequiredSecUserId() );
					schema.getTableSecSysGrpMemb().deleteSecSysGrpMembByLoginIdx( Authorization,
						existing.getRequiredLoginId() );
					schema.getTableSecClusGrpMemb().deleteSecClusGrpMembByLoginIdx( Authorization,
						existing.getRequiredLoginId() );
					schema.getTableSecTentGrpMemb().deleteSecTentGrpMembByUserIdx( Authorization,
						existing.getRequiredLoginId() );
					schema.getTableSecUserPassword().deleteSecUserPasswordByIdIdx( Authorization,
						existing.getRequiredSecUserId() );
					schema.getTableSecUserPWReset().deleteSecUserPWResetByIdIdx( Authorization,
						existing.getRequiredSecUserId() );
					schema.getTableSecUserEMConf().deleteSecUserEMConfByIdIdx( Authorization,
						existing.getRequiredSecUserId() );
		SecureBuffSecUserByULoginIdxKey keyULoginIdx = (SecureBuffSecUserByULoginIdxKey)schema.getSecureBuffFactory().getFactorySecUser().newByULoginIdxKey();
		keyULoginIdx.setRequiredLoginId( existing.getRequiredLoginId() );

		SecureBuffSecUserByEMAddrIdxKey keyEMAddrIdx = (SecureBuffSecUserByEMAddrIdxKey)schema.getSecureBuffFactory().getFactorySecUser().newByEMAddrIdxKey();
		keyEMAddrIdx.setRequiredEMailAddress( existing.getRequiredEMailAddress() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, SecureBuffSecUser > subdict;

		dictByPKey.remove( pkey );

		dictByULoginIdx.remove( keyULoginIdx );

		subdict = dictByEMAddrIdx.get( keyEMAddrIdx );
		subdict.remove( pkey );

	}
	@Override
	public void deleteSecUserByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		SecureBuffSecUser cur;
		LinkedList<SecureBuffSecUser> matchSet = new LinkedList<SecureBuffSecUser>();
		Iterator<SecureBuffSecUser> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffSecUser> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffSecUser)(schema.getTableSecUser().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecUserId() ));
			deleteSecUser( Authorization, cur );
		}
	}

	@Override
	public void deleteSecUserByULoginIdx( ISecureAuthorization Authorization,
		String argLoginId )
	{
		SecureBuffSecUserByULoginIdxKey key = (SecureBuffSecUserByULoginIdxKey)schema.getSecureBuffFactory().getFactorySecUser().newByULoginIdxKey();
		key.setRequiredLoginId( argLoginId );
		deleteSecUserByULoginIdx( Authorization, key );
	}

	@Override
	public void deleteSecUserByULoginIdx( ISecureAuthorization Authorization,
		ISecureSecUserByULoginIdxKey argKey )
	{
		SecureBuffSecUser cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffSecUser> matchSet = new LinkedList<SecureBuffSecUser>();
		Iterator<SecureBuffSecUser> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffSecUser> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffSecUser)(schema.getTableSecUser().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecUserId() ));
			deleteSecUser( Authorization, cur );
		}
	}

	@Override
	public void deleteSecUserByEMAddrIdx( ISecureAuthorization Authorization,
		String argEMailAddress )
	{
		SecureBuffSecUserByEMAddrIdxKey key = (SecureBuffSecUserByEMAddrIdxKey)schema.getSecureBuffFactory().getFactorySecUser().newByEMAddrIdxKey();
		key.setRequiredEMailAddress( argEMailAddress );
		deleteSecUserByEMAddrIdx( Authorization, key );
	}

	@Override
	public void deleteSecUserByEMAddrIdx( ISecureAuthorization Authorization,
		ISecureSecUserByEMAddrIdxKey argKey )
	{
		SecureBuffSecUser cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffSecUser> matchSet = new LinkedList<SecureBuffSecUser>();
		Iterator<SecureBuffSecUser> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffSecUser> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffSecUser)(schema.getTableSecUser().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecUserId() ));
			deleteSecUser( Authorization, cur );
		}
	}
}
