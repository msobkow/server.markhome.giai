
// Description: Java 25 in-memory RAM DbIO implementation for SecUserPassword.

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
 *	SecureRamSecUserPasswordTable in-memory RAM DbIO implementation
 *	for SecUserPassword.
 */
public class SecureRamSecUserPasswordTable
	implements ISecureSecUserPasswordTable
{
	private ISecureSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				SecureBuffSecUserPassword > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				SecureBuffSecUserPassword >();
	private Map< SecureBuffSecUserPasswordBySetStampIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					SecureBuffSecUserPassword >> dictBySetStampIdx
		= new HashMap< SecureBuffSecUserPasswordBySetStampIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					SecureBuffSecUserPassword >>();

	public SecureRamSecUserPasswordTable( ISecureSchema argSchema ) {
		schema = argSchema;
	}

	public SecureBuffSecUserPassword ensureRec(ISecureSecUserPassword rec) {
		return (((SecureBuffSecUserPasswordFactoryService)(schema.getSecureBuffFactory().getFactorySecUserPassword())).ensureRec(rec));
	}

	@Override
	public ISecureSecUserPassword createSecUserPassword( ISecureAuthorization Authorization,
		ISecureSecUserPassword iBuff )
	{
		final String S_ProcName = "createSecUserPassword";
		
		SecureBuffSecUserPassword Buff = (SecureBuffSecUserPassword)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = Buff.getRequiredSecUserId();
		pkey = Buff.getRequiredSecUserId();
		Buff.setRequiredContainerUser( pkey );
		Buff.setRequiredSecUserId( pkey );
		SecureBuffSecUserPasswordBySetStampIdxKey keySetStampIdx = (SecureBuffSecUserPasswordBySetStampIdxKey)schema.getSecureBuffFactory().getFactorySecUserPassword().newBySetStampIdxKey();
		keySetStampIdx.setRequiredPWSetStamp( Buff.getRequiredPWSetStamp() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableSecUser().readDerivedByIdIdx( Authorization,
						Buff.getRequiredSecUserId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"SecUser",
						"SecUser",
						"SecUser",
						"SecUser",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, SecureBuffSecUserPassword > subdictSetStampIdx;
		if( dictBySetStampIdx.containsKey( keySetStampIdx ) ) {
			subdictSetStampIdx = dictBySetStampIdx.get( keySetStampIdx );
		}
		else {
			subdictSetStampIdx = new HashMap< $implCommaIJavaOptAtomType$, SecureBuffSecUserPassword >();
			dictBySetStampIdx.put( keySetStampIdx, subdictSetStampIdx );
		}
		subdictSetStampIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == ISecureSecUserPassword.CLASS_CODE) {
				SecureBuffSecUserPassword retbuff = ((SecureBuffSecUserPassword)(schema.getSecureBuffFactory().getFactorySecUserPassword().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public ISecureSecUserPassword readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamSecUserPassword.readDerived";
		ISecureSecUserPassword buff;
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
	public ISecureSecUserPassword lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamSecUserPassword.lockDerived";
		ISecureSecUserPassword buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecUserPassword[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "SecureRamSecUserPassword.readAllDerived";
		ISecureSecUserPassword[] retList = new ISecureSecUserPassword[ dictByPKey.values().size() ];
		Iterator< SecureBuffSecUserPassword > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public ISecureSecUserPassword[] readDerivedBySetStampIdx( ISecureAuthorization Authorization,
		LocalDateTime PWSetStamp )
	{
		final String S_ProcName = "SecureRamSecUserPassword.readDerivedBySetStampIdx";
		SecureBuffSecUserPasswordBySetStampIdxKey key = (SecureBuffSecUserPasswordBySetStampIdxKey)schema.getSecureBuffFactory().getFactorySecUserPassword().newBySetStampIdxKey();

		key.setRequiredPWSetStamp( PWSetStamp );
		ISecureSecUserPassword[] recArray;
		if( dictBySetStampIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, SecureBuffSecUserPassword > subdictSetStampIdx
				= dictBySetStampIdx.get( key );
			recArray = new ISecureSecUserPassword[ subdictSetStampIdx.size() ];
			Iterator< SecureBuffSecUserPassword > iter = subdictSetStampIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, SecureBuffSecUserPassword > subdictSetStampIdx
				= new HashMap< $implCommaIJavaOptAtomType$, SecureBuffSecUserPassword >();
			dictBySetStampIdx.put( key, subdictSetStampIdx );
			recArray = new ISecureSecUserPassword[0];
		}
		return( recArray );
	}

	@Override
	public ISecureSecUserPassword readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SecUserId )
	{
		final String S_ProcName = "SecureRamSecUserPassword.readDerivedByIdIdx() ";
		ISecureSecUserPassword buff;
		if( dictByPKey.containsKey( SecUserId ) ) {
			buff = dictByPKey.get( SecUserId );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecUserPassword readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "SecureRamSecUserPassword.readRec";
		ISecureSecUserPassword buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureSecUserPassword.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecUserPassword lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		ISecureSecUserPassword buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != ISecureSecUserPassword.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public ISecureSecUserPassword[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "SecureRamSecUserPassword.readAllRec";
		ISecureSecUserPassword buff;
		ArrayList<ISecureSecUserPassword> filteredList = new ArrayList<ISecureSecUserPassword>();
		ISecureSecUserPassword[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureSecUserPassword.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new ISecureSecUserPassword[0] ) );
	}

	@Override
	public ISecureSecUserPassword readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash256 SecUserId )
	{
		final String S_ProcName = "SecureRamSecUserPassword.readRecByIdIdx() ";
		ISecureSecUserPassword buff = readDerivedByIdIdx( Authorization,
			SecUserId );
		if( ( buff != null ) && ( buff.getClassCode() == ISecureSecUserPassword.CLASS_CODE ) ) {
			return( (ISecureSecUserPassword)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public ISecureSecUserPassword[] readRecBySetStampIdx( ISecureAuthorization Authorization,
		LocalDateTime PWSetStamp )
	{
		final String S_ProcName = "SecureRamSecUserPassword.readRecBySetStampIdx() ";
		ISecureSecUserPassword buff;
		ArrayList<ISecureSecUserPassword> filteredList = new ArrayList<ISecureSecUserPassword>();
		ISecureSecUserPassword[] buffList = readDerivedBySetStampIdx( Authorization,
			PWSetStamp );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == ISecureSecUserPassword.CLASS_CODE ) ) {
				filteredList.add( (ISecureSecUserPassword)buff );
			}
		}
		return( filteredList.toArray( new ISecureSecUserPassword[0] ) );
	}

	public ISecureSecUserPassword updateSecUserPassword( ISecureAuthorization Authorization,
		ISecureSecUserPassword iBuff )
	{
		SecureBuffSecUserPassword Buff = (SecureBuffSecUserPassword)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		SecureBuffSecUserPassword existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateSecUserPassword",
				"Existing record not found",
				"Existing record not found",
				"SecUserPassword",
				"SecUserPassword",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateSecUserPassword",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		SecureBuffSecUserPasswordBySetStampIdxKey existingKeySetStampIdx = (SecureBuffSecUserPasswordBySetStampIdxKey)schema.getSecureBuffFactory().getFactorySecUserPassword().newBySetStampIdxKey();
		existingKeySetStampIdx.setRequiredPWSetStamp( existing.getRequiredPWSetStamp() );

		SecureBuffSecUserPasswordBySetStampIdxKey newKeySetStampIdx = (SecureBuffSecUserPasswordBySetStampIdxKey)schema.getSecureBuffFactory().getFactorySecUserPassword().newBySetStampIdxKey();
		newKeySetStampIdx.setRequiredPWSetStamp( Buff.getRequiredPWSetStamp() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableSecUser().readDerivedByIdIdx( Authorization,
						Buff.getRequiredSecUserId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateSecUserPassword",
						"Container",
						"Container",
						"SecUser",
						"SecUser",
						"SecUser",
						"SecUser",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, SecureBuffSecUserPassword > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictBySetStampIdx.get( existingKeySetStampIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictBySetStampIdx.containsKey( newKeySetStampIdx ) ) {
			subdict = dictBySetStampIdx.get( newKeySetStampIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, SecureBuffSecUserPassword >();
			dictBySetStampIdx.put( newKeySetStampIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteSecUserPassword( ISecureAuthorization Authorization,
		ISecureSecUserPassword iBuff )
	{
		final String S_ProcName = "SecureRamSecUserPasswordTable.deleteSecUserPassword() ";
		SecureBuffSecUserPassword Buff = (SecureBuffSecUserPassword)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		SecureBuffSecUserPassword existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSecUserPassword",
				pkey );
		}
		SecureBuffSecUserPasswordBySetStampIdxKey keySetStampIdx = (SecureBuffSecUserPasswordBySetStampIdxKey)schema.getSecureBuffFactory().getFactorySecUserPassword().newBySetStampIdxKey();
		keySetStampIdx.setRequiredPWSetStamp( existing.getRequiredPWSetStamp() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, SecureBuffSecUserPassword > subdict;

		dictByPKey.remove( pkey );

		subdict = dictBySetStampIdx.get( keySetStampIdx );
		subdict.remove( pkey );

	}
	@Override
	public void deleteSecUserPasswordByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		SecureBuffSecUserPassword cur;
		LinkedList<SecureBuffSecUserPassword> matchSet = new LinkedList<SecureBuffSecUserPassword>();
		Iterator<SecureBuffSecUserPassword> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffSecUserPassword> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffSecUserPassword)(schema.getTableSecUserPassword().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecUserId() ));
			deleteSecUserPassword( Authorization, cur );
		}
	}

	@Override
	public void deleteSecUserPasswordBySetStampIdx( ISecureAuthorization Authorization,
		LocalDateTime argPWSetStamp )
	{
		SecureBuffSecUserPasswordBySetStampIdxKey key = (SecureBuffSecUserPasswordBySetStampIdxKey)schema.getSecureBuffFactory().getFactorySecUserPassword().newBySetStampIdxKey();
		key.setRequiredPWSetStamp( argPWSetStamp );
		deleteSecUserPasswordBySetStampIdx( Authorization, key );
	}

	@Override
	public void deleteSecUserPasswordBySetStampIdx( ISecureAuthorization Authorization,
		ISecureSecUserPasswordBySetStampIdxKey argKey )
	{
		SecureBuffSecUserPassword cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<SecureBuffSecUserPassword> matchSet = new LinkedList<SecureBuffSecUserPassword>();
		Iterator<SecureBuffSecUserPassword> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<SecureBuffSecUserPassword> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (SecureBuffSecUserPassword)(schema.getTableSecUserPassword().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecUserId() ));
			deleteSecUserPassword( Authorization, cur );
		}
	}
}
